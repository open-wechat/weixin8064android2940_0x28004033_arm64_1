package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.animation.Animation;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f158445d;

    /* renamed from: e */
    public final /* synthetic */ View f158446e;

    /* renamed from: f */
    public final /* synthetic */ j f158447f;

    public e(j jVar, View view, View view2) {
        this.f158447f = jVar;
        this.f158445d = view;
        this.f158446e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper$1");
        View view = this.f158446e;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        j jVar = this.f158447f;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("initCommentView", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        View view2 = this.f158445d;
        pw3.i iVar = (pw3.i) view2.getTag();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/AdNotLikeHelper", "initCommentView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/AdNotLikeHelper", "initCommentView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        jVar.f159543h = true;
        f fVar = new f(jVar);
        Animation animation = jVar.f159541f;
        animation.setAnimationListener(fVar);
        view.startAnimation(animation);
        TextView textView = (TextView) view.findViewById(R.id.l4);
        jVar.f159548m = textView;
        textView.setTag(iVar);
        pw3.h hVar = iVar.f331485a;
        if (hVar == null || hVar.f331472a == null) {
            z16 = false;
        } else {
            ADInfo aDInfo = hVar.f331473b;
            String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
            String str = "zh_CN".equals(strF) ? aDInfo.adDislikeInfoTitle_cn : ("zh_TW".equals(strF) || "zh_HK".equals(strF)) ? aDInfo.adDislikeInfoTitle_tw : aDInfo.adDislikeInfoTitle_en;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                jVar.f159548m.setText(str);
            }
            z16 = aDInfo.forbidClick;
        }
        ListView listView = (ListView) view.findViewById(R.id.kz);
        jVar.f159549n = listView;
        listView.setAdapter((ListAdapter) new k(jVar.f159536a, (pw3.i) view2.getTag()));
        if (z16) {
            jVar.f159549n.setClickable(false);
            jVar.f159549n.setOnItemClickListener(null);
        } else {
            jVar.f159549n.setClickable(true);
            jVar.f159549n.setOnItemClickListener(jVar.f159537b.O);
        }
        jVar.f159548m.setClickable(false);
        jVar.f159550o = view;
        SnsMethodCalculate.markEndTimeMs("initCommentView", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper$1");
    }
}
