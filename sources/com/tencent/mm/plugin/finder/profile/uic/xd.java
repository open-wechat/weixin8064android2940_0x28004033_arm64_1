package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class xd extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ de f117485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(de deVar) {
        super(3);
        this.f117485d = deVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        View viewFindViewById;
        View viewFindViewById2;
        TextView textView;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        List list = (List) obj3;
        de deVar = this.f117485d;
        if (!zBooleanValue && !zBooleanValue2) {
            deVar.C3().setHasBottomMore(false);
            View f200111x = deVar.C3().getF200111x();
            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView.setText(R.string.el3);
            }
            View f200111x2 = deVar.C3().getF200111x();
            TextView textView2 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View f200111x3 = deVar.C3().getF200111x();
            View viewFindViewById3 = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById3;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileQQMusicUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileQQMusicUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Activity context = deVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((FinderProfileUiStyleUIC) zVar.a((AppCompatActivity) context).a(FinderProfileUiStyleUIC.class)).o1()) {
                View f200111x4 = deVar.C3().getF200111x();
                if (f200111x4 != null && (viewFindViewById2 = f200111x4.findViewById(R.id.ilg)) != null) {
                    viewFindViewById2.setBackgroundColor(deVar.getResources().getColor(R.color.a9e));
                }
            } else {
                View f200111x5 = deVar.C3().getF200111x();
                if (f200111x5 != null && (viewFindViewById = f200111x5.findViewById(R.id.ilg)) != null) {
                    viewFindViewById.setBackgroundColor(deVar.getResources().getColor(R.color.aaw));
                }
            }
        }
        AppCompatActivity activity = deVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        od odVar = (od) d05.z.f207384a.a(activity).a(od.class);
        wd wdVar = new wd(deVar);
        odVar.getClass();
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119306y7).getValue()).p()).intValue() == 1) {
            kotlinx.coroutines.l.d(odVar.getLifecycleScope(), null, null, new md(list, odVar, wdVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
