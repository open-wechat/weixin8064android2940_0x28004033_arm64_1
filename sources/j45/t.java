package j45;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonActivity;
import com.tencent.mm.ui.vas.VASCommonForPadActivity;

/* loaded from: classes8.dex */
public abstract class t {
    public static final ViewGroup a(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        if (activity instanceof VASActivity) {
            VASActivity vASActivity = (VASActivity) activity;
            if (vASActivity.isPageFragmentMode()) {
                View viewW = vASActivity.getController().w();
                kotlin.jvm.internal.o.e(viewW, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewW;
            }
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        kotlin.jvm.internal.o.d(viewFindViewById);
        return (ViewGroup) viewFindViewById;
    }

    public static final boolean b(Context context) {
        Intent intent;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (intent = activity.getIntent()) == null) {
            return false;
        }
        return c(intent);
    }

    public static final boolean c(Intent intent) {
        if (intent != null) {
            return intent.getBooleanExtra(VASActivity.KEY_IS_FRAGMENT_MODE, false);
        }
        return false;
    }

    public static final boolean d(Intent intent, int i16) {
        String className;
        kotlin.jvm.internal.o.g(intent, "<this>");
        f fVar = VASActivity.Companion;
        fVar.getClass();
        if (!VASActivity.vasController.e()) {
            return false;
        }
        if ((i16 & intent.getIntExtra(VASActivity.KEY_VAS_START_MODE, 3)) == 0) {
            return false;
        }
        ComponentName component = intent.getComponent();
        if (component == null || (className = component.getClassName()) == null) {
            className = "";
        }
        if (!(kotlin.jvm.internal.o.b(className, VASCommonForPadActivity.class.getName()) ? true : kotlin.jvm.internal.o.b(className, VASCommonActivity.class.getName())) && intent.getBooleanExtra(VASActivity.KEY_ACTIVITY_SUPPORT_VAS, false)) {
            return true;
        }
        fVar.getClass();
        if (!VASActivity.vasController.d(className)) {
            return false;
        }
        for (Class<?> cls = Class.forName(className); cls.getSuperclass() != null; cls = cls.getSuperclass()) {
            if (kotlin.jvm.internal.o.b(cls.getSuperclass(), VASActivity.class)) {
                return true;
            }
        }
        return false;
    }

    public static final Intent e(Intent intent, boolean z16) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        intent.putExtra(VASActivity.KEY_ACTIVITY_SUPPORT_VAS, z16);
        return intent;
    }
}
