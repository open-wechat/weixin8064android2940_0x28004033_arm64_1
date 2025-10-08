package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.jo1;
import wq4.wc1;
import wq4.wf1;

/* loaded from: classes3.dex */
public final class cn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f106260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f106261e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn(kn knVar, FinderJumpInfo finderJumpInfo) {
        super(0);
        this.f106260d = knVar;
        this.f106261e = finderJumpInfo;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        ImageView imageView;
        AtomicBoolean atomicBoolean;
        kn knVar = this.f106260d;
        Object obj = knVar.A.get(knVar.f107204v);
        dm dmVar = (dm) obj;
        if (!((dmVar == null || (atomicBoolean = dmVar.f106402d) == null || atomicBoolean.get()) ? false : true)) {
            obj = null;
        }
        dm dmVar2 = (dm) obj;
        if (dmVar2 != null) {
            kn knVar2 = this.f106260d;
            FinderJumpInfo finderJumpInfo = this.f106261e;
            knVar2.K0(0);
            ((h62.t) knVar2.P0(h62.t.class)).f259302g.postValue(null);
            dmVar2.f106402d.getAndSet(true);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "[showGiftAllLiveNotify], ", null);
            dmVar2.c();
            wf1 wf1VarB = qb2.i.f334463a.b(finderJumpInfo.getExt_info());
            com.tencent.mm.protobuf.g ext_buff = finderJumpInfo.getExt_buff();
            if (ext_buff != null) {
                wc1 wc1Var = new wc1();
                wc1Var.parseFrom(ext_buff.g());
                TextView textView = dmVar2.f106413o.f106780c;
                if (textView != null) {
                    textView.setText(wc1Var.getString(4));
                }
                jo1 jo1Var = (jo1) wc1Var.getCustom(3);
                if (jo1Var != null && (imageView = dmVar2.f106413o.f106779b) != null) {
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    p1Var.e().c(new oe2.z3(jo1Var.getString(2), com.tencent.mm.plugin.finder.storage.f40.f119622f), imageView, p1Var.h(oe2.o1.f319029h));
                }
            }
            View view = dmVar2.f106413o.f106778a;
            if (view != null) {
                view.setOnClickListener(new an(wf1VarB, finderJumpInfo, knVar2));
            }
            p62.r3 r3Var = p62.r3.f325098a;
            if (wf1VarB == null || (string = wf1VarB.getString(0)) == null) {
                string = "";
            }
            r3Var.a(1, string);
            ValueAnimator valueAnimator = (ValueAnimator) ((ConcurrentHashMap) knVar2.B).get(knVar2.f107204v);
            if (valueAnimator != null) {
                valueAnimator.setDuration(5500L);
                valueAnimator.setEvaluator(new he2.m(500, 5000, new bn(knVar2)));
            }
            ValueAnimator valueAnimator2 = (ValueAnimator) ((ConcurrentHashMap) knVar2.B).get(knVar2.f107204v);
            if (valueAnimator2 != null) {
                valueAnimator2.start();
            }
            dmVar2.f106416r = nt0.kc.c();
        }
        return oh5.f0.f319900a;
    }
}
