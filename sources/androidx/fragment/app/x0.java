package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public class x0 implements LayoutInflater.Factory2 {

    /* renamed from: d, reason: collision with root package name */
    public final FragmentManager f7187d;

    public x0(FragmentManager fragmentManager) {
        this.f7187d = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        d2 d2VarCreateOrGetFragmentStateManager;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        FragmentManager fragmentManager = this.f7187d;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, fragmentManager);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o4.a.f316449a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = Fragment.class.isAssignableFrom(u0.b(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id6 = view != null ? view.getId() : 0;
                if (id6 == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                Fragment fragmentFindFragmentById = resourceId != -1 ? fragmentManager.findFragmentById(resourceId) : null;
                if (fragmentFindFragmentById == null && string != null) {
                    fragmentFindFragmentById = fragmentManager.findFragmentByTag(string);
                }
                if (fragmentFindFragmentById == null && id6 != -1) {
                    fragmentFindFragmentById = fragmentManager.findFragmentById(id6);
                }
                if (fragmentFindFragmentById == null) {
                    fragmentFindFragmentById = fragmentManager.getFragmentFactory().a(context.getClassLoader(), attributeValue);
                    fragmentFindFragmentById.mFromLayout = true;
                    fragmentFindFragmentById.mFragmentId = resourceId != 0 ? resourceId : id6;
                    fragmentFindFragmentById.mContainerId = id6;
                    fragmentFindFragmentById.mTag = string;
                    fragmentFindFragmentById.mInLayout = true;
                    fragmentFindFragmentById.mFragmentManager = fragmentManager;
                    fragmentFindFragmentById.mHost = fragmentManager.getHost();
                    fragmentFindFragmentById.onInflate(fragmentManager.getHost().f7169e, attributeSet, fragmentFindFragmentById.mSavedFragmentState);
                    d2VarCreateOrGetFragmentStateManager = fragmentManager.addFragment(fragmentFindFragmentById);
                    if (FragmentManager.isLoggingEnabled(2)) {
                        fragmentFindFragmentById.toString();
                        Integer.toHexString(resourceId);
                    }
                } else {
                    if (fragmentFindFragmentById.mInLayout) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id6) + " with another fragment for " + attributeValue);
                    }
                    fragmentFindFragmentById.mInLayout = true;
                    fragmentFindFragmentById.mFragmentManager = fragmentManager;
                    fragmentFindFragmentById.mHost = fragmentManager.getHost();
                    fragmentFindFragmentById.onInflate(fragmentManager.getHost().f7169e, attributeSet, fragmentFindFragmentById.mSavedFragmentState);
                    d2VarCreateOrGetFragmentStateManager = fragmentManager.createOrGetFragmentStateManager(fragmentFindFragmentById);
                    if (FragmentManager.isLoggingEnabled(2)) {
                        fragmentFindFragmentById.toString();
                        Integer.toHexString(resourceId);
                    }
                }
                fragmentFindFragmentById.mContainer = (ViewGroup) view;
                d2VarCreateOrGetFragmentStateManager.j();
                d2VarCreateOrGetFragmentStateManager.i();
                View view2 = fragmentFindFragmentById.mView;
                if (view2 == null) {
                    throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (fragmentFindFragmentById.mView.getTag() == null) {
                    fragmentFindFragmentById.mView.setTag(string);
                }
                fragmentFindFragmentById.mView.addOnAttachStateChangeListener(new w0(this, d2VarCreateOrGetFragmentStateManager));
                return fragmentFindFragmentById.mView;
            }
        }
        return null;
    }
}
