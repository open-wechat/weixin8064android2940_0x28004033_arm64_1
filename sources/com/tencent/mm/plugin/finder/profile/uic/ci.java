package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ci extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ hi f116668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci(hi hiVar) {
        super(0);
        this.f116668d = hiVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        View viewFindViewById2;
        hi hiVar = this.f116668d;
        hiVar.B3().setHasBottomMore(false);
        View f200111x = hiVar.B3().getF200111x();
        if (f200111x != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTemplateUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTemplateUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View f200111x2 = hiVar.B3().getF200111x();
        TextView textView = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View f200111x3 = hiVar.B3().getF200111x();
        View viewFindViewById3 = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
        if (viewFindViewById3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            View view = viewFindViewById3;
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTemplateUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTemplateUIC", "onFetchEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Activity context = hiVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((FinderProfileUiStyleUIC) zVar.a((AppCompatActivity) context).a(FinderProfileUiStyleUIC.class)).o1()) {
            View f200111x4 = hiVar.B3().getF200111x();
            if (f200111x4 != null && (viewFindViewById2 = f200111x4.findViewById(R.id.ilg)) != null) {
                viewFindViewById2.setBackgroundColor(hiVar.getResources().getColor(R.color.a9e));
            }
        } else {
            View f200111x5 = hiVar.B3().getF200111x();
            if (f200111x5 != null && (viewFindViewById = f200111x5.findViewById(R.id.ilg)) != null) {
                viewFindViewById.setBackgroundColor(hiVar.getResources().getColor(R.color.aaw));
            }
        }
        return oh5.f0.f319900a;
    }
}
