package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.tb2;
import wq4.xe2;

/* loaded from: classes2.dex */
public final class r50 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f127617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f127618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f127619f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127620g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f127621h;

    public r50(List list, FinderThumbPlayerProxy finderThumbPlayerProxy, FinderSpeedControlUIC finderSpeedControlUIC, c75.s0 s0Var, di5.a aVar) {
        this.f127617d = list;
        this.f127618e = finderThumbPlayerProxy;
        this.f127619f = finderSpeedControlUIC;
        this.f127620g = s0Var;
        this.f127621h = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        FinderSpeedControlUIC finderSpeedControlUIC;
        String string;
        FeedData feedData;
        xe2 dramaInfo;
        tb2 tb2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC$showSpeedControlArea$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) tag).floatValue();
        Iterator it = this.f127617d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            finderSpeedControlUIC = this.f127619f;
            if (!zHasNext) {
                break;
            }
            TextView textView = (TextView) it.next();
            if (kotlin.jvm.internal.o.b(textView, view)) {
                if (textView != null) {
                    textView.setTextColor(finderSpeedControlUIC.getContext().getResources().getColor(R.color.f35342m));
                }
            } else if (textView != null) {
                textView.setTextColor(-1);
            }
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f127618e;
        xm2.ha f122832n = finderThumbPlayerProxy.getF122832n();
        if (f122832n != null && (feedData = f122832n.f424940f) != null && (dramaInfo = feedData.getDramaInfo()) != null && (tb2Var = (tb2) dramaInfo.getCustom(0)) != null) {
            to2.i2 i2Var = (to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class);
            Long lValueOf = Long.valueOf(tb2Var.getLong(0));
            Activity context = finderSpeedControlUIC.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            i2Var.K3(lValueOf, jzVar != null ? Integer.valueOf(jzVar.J3().getInteger(5)) : null, fFloatValue);
        }
        finderThumbPlayerProxy.setPlaySpeed(fFloatValue);
        if (finderSpeedControlUIC.getContext().getResources().getConfiguration().orientation != 2) {
            boolean z16 = fFloatValue == 1.0f;
            c75.s0 s0Var = this.f127620g;
            jn2.j jVar = finderSpeedControlUIC.f125640w;
            if (z16) {
                jVar.e(false, s0Var, "");
            } else {
                String string2 = finderSpeedControlUIC.getContext().getString(R.string.ntk, finderSpeedControlUIC.Q3(fFloatValue));
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                jVar.e(true, s0Var, string2);
            }
        }
        String videoMediaId = finderThumbPlayerProxy.getVideoMediaId();
        oh5.g gVar = ue2.d.f372593w;
        oh5.g gVar2 = ue2.d.f372593w;
        FinderThumbPlayerProxy videoView = ((ue2.d) gVar2.getValue()).m2().getVideoView();
        if (kotlin.jvm.internal.o.b(videoMediaId, videoView != null ? videoView.getVideoMediaId() : null)) {
            ue2.d dVar = (ue2.d) gVar2.getValue();
            if (dVar.B1()) {
                FinderThumbPlayerProxy videoView2 = dVar.m2().getVideoView();
                if (videoView2 != null) {
                    videoView2.setPlaySpeed(fFloatValue);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("BaseFinderMiniViewHelper", "setPlaySpeed, do not have ball", null);
            }
        }
        FinderSpeedControlUIC.M3(this.f127619f, false, false, fFloatValue, 3, null);
        di5.a aVar = this.f127621h;
        if (aVar != null) {
            aVar.invoke();
        }
        b50 b50Var = FinderSpeedControlUIC.B;
        int iC = b50Var.c(fFloatValue);
        Activity context2 = finderSpeedControlUIC.getContext();
        Activity context3 = finderSpeedControlUIC.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        String strA = b50Var.a(context3, fFloatValue);
        if (fFloatValue == 0.5f) {
            string = context3.getString(R.string.nzj, strA);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else {
            if (fFloatValue == 1.0f) {
                string = context3.getString(R.string.nzk);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else {
                if (fFloatValue == 1.25f) {
                    string = context3.getString(R.string.nzj, strA);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else {
                    if (fFloatValue == 1.5f) {
                        string = context3.getString(R.string.nzj, strA);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                    } else {
                        if (fFloatValue == 2.0f) {
                            string = context3.getString(R.string.nzj, strA);
                            kotlin.jvm.internal.o.f(string, "getString(...)");
                        } else {
                            if (fFloatValue == 3.0f) {
                                string = context3.getString(R.string.nzj, strA);
                                kotlin.jvm.internal.o.f(string, "getString(...)");
                            } else {
                                string = context3.getString(R.string.nzk);
                                kotlin.jvm.internal.o.f(string, "getString(...)");
                            }
                        }
                    }
                }
            }
        }
        tw4.u7.makeText(context2, string, 0).show();
        WeImageView weImageView = (WeImageView) finderSpeedControlUIC.getActivity().findViewById(R.id.iqj);
        if (weImageView != null) {
            weImageView.setImageResource(iC);
        }
        WeImageView weImageView2 = (WeImageView) finderSpeedControlUIC.getActivity().findViewById(R.id.f42654kx3);
        if (weImageView2 != null) {
            weImageView2.setImageResource(iC);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC$showSpeedControlArea$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
