package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class x extends c2 implements n {

    /* renamed from: d */
    public final PreferenceGroup f7522d;

    /* renamed from: e */
    public List f7523e;

    /* renamed from: f */
    public List f7524f;

    /* renamed from: g */
    public final List f7525g;

    /* renamed from: h */
    public w f7526h;

    /* renamed from: i */
    public final Handler f7527i;

    /* renamed from: m */
    public final d f7528m;

    /* renamed from: n */
    public final Runnable f7529n;

    public x(PreferenceGroup preferenceGroup) {
        Handler handler = new Handler();
        this.f7526h = new w();
        this.f7529n = new v(this);
        this.f7522d = preferenceGroup;
        this.f7527i = handler;
        this.f7528m = new d(preferenceGroup, this);
        preferenceGroup.L = this;
        this.f7523e = new ArrayList();
        this.f7524f = new ArrayList();
        this.f7525g = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup).X);
        } else {
            setHasStableIds(true);
        }
        x();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f7523e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        if (hasStableIds()) {
            return w(i16).i();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        Preference preferenceW = w(i16);
        w wVar = this.f7526h;
        if (wVar == null) {
            wVar = new w();
        }
        wVar.f7521c = preferenceW.getClass().getName();
        wVar.f7519a = preferenceW.f7422J;
        wVar.f7520b = preferenceW.K;
        this.f7526h = wVar;
        ArrayList arrayList = (ArrayList) this.f7525g;
        int iIndexOf = arrayList.indexOf(wVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = arrayList.size();
        arrayList.add(new w(this.f7526h));
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        w(i16).r((f0) h3Var);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        w wVar = (w) ((ArrayList) this.f7525g).get(i16);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, g0.f7491a);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            Context context = viewGroup.getContext();
            Object obj = u3.j.f369215a;
            drawable = u3.e.b(context, R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(wVar.f7519a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.q(viewInflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i17 = wVar.f7520b;
            if (i17 != 0) {
                layoutInflaterFrom.inflate(i17, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new f0(viewInflate);
    }

    public final void v(List list, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.R);
        }
        int iM = preferenceGroup.M();
        for (int i16 = 0; i16 < iM; i16++) {
            Preference preferenceL = preferenceGroup.L(i16);
            list.add(preferenceL);
            w wVar = new w();
            wVar.f7521c = preferenceL.getClass().getName();
            wVar.f7519a = preferenceL.f7422J;
            wVar.f7520b = preferenceL.K;
            ArrayList arrayList = (ArrayList) this.f7525g;
            if (!arrayList.contains(wVar)) {
                arrayList.add(wVar);
            }
            if (preferenceL instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceL;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    v(list, preferenceGroup2);
                }
            }
            preferenceL.L = this;
        }
    }

    public Preference w(int i16) {
        if (i16 < 0 || i16 >= getItemCount()) {
            return null;
        }
        return (Preference) this.f7523e.get(i16);
    }

    public void x() {
        Iterator it = this.f7524f.iterator();
        while (it.hasNext()) {
            ((Preference) it.next()).L = null;
        }
        ArrayList arrayList = new ArrayList(this.f7524f.size());
        PreferenceGroup preferenceGroup = this.f7522d;
        v(arrayList, preferenceGroup);
        this.f7523e = this.f7528m.a(preferenceGroup);
        this.f7524f = arrayList;
        c0 c0Var = preferenceGroup.f7424e;
        notifyDataSetChanged();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((Preference) it5.next()).getClass();
        }
    }
}
