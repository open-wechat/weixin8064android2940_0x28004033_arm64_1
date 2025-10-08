package com.tencent.mm.plugin.mv.ui.uic;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class g6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f142328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h6 f142329e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f142330f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d74.u f142331g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(h6 h6Var, FrameLayout frameLayout, d74.u uVar, Continuation continuation) {
        super(2, continuation);
        this.f142329e = h6Var;
        this.f142330f = frameLayout;
        this.f142331g = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g6(this.f142329e, this.f142330f, this.f142331g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f142328d;
        h6 h6Var = this.f142329e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            f6 f6Var = new f6(h6Var, null);
            this.f142328d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, f6Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LinkedList linkedList = (LinkedList) obj;
        com.tencent.mm.sdk.platformtools.m2.j(h6Var.f142364d, "init mediaInfoList:" + linkedList.size(), null);
        boolean zIsEmpty = linkedList.isEmpty();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zIsEmpty) {
            return f0Var;
        }
        FrameLayout frameLayout = this.f142330f;
        frameLayout.setAlpha(0.0f);
        oa0.t tVar = (oa0.t) bv4.n0.c(oa0.t.class);
        AppCompatActivity context = h6Var.getActivity();
        ((na0.c0) tVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        MultiMediaEffectVideoLayout multiMediaEffectVideoLayout = new MultiMediaEffectVideoLayout(context);
        multiMediaEffectVideoLayout.setId(R.id.k0o);
        multiMediaEffectVideoLayout.setMediaChangeListener(this.f142331g);
        multiMediaEffectVideoLayout.setMvMusicProxy(new c6());
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.removeAllViews();
        frameLayout.addView(multiMediaEffectVideoLayout, layoutParams);
        multiMediaEffectVideoLayout.setMute(true);
        multiMediaEffectVideoLayout.setLoop(true);
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((x64.f) next).f342879o > 0) {
                arrayList.add(next);
            }
        }
        multiMediaEffectVideoLayout.setMediaList(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(multiMediaEffectVideoLayout.f164569d, "startIgnoreMusicPosition", null);
        multiMediaEffectVideoLayout.f164571f.k();
        multiMediaEffectVideoLayout.f164572g = -1L;
        boolean z16 = h6Var.f142372o;
        String str = h6Var.f142364d;
        if (z16) {
            h6Var.f142372o = false;
            if (h6Var.getIntent().getBooleanExtra("key_seek_to_start", false)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "first time play and music seek to start", null);
            } else {
                int iA = ca3.t.g().a().a();
                d74.c cVar = h6Var.f142371n;
                if (cVar != null) {
                    ((MultiMediaEffectVideoLayout) cVar).d(iA);
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "first time play and music seek to " + iA, null);
            }
        } else {
            int iA2 = ca3.t.g().a().a();
            d74.c cVar2 = h6Var.f142371n;
            if (cVar2 != null) {
                ((MultiMediaEffectVideoLayout) cVar2).d(iA2);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "first time play and music seek to " + iA2, null);
        }
        multiMediaEffectVideoLayout.setOnProgressCallback(new d6(h6Var));
        multiMediaEffectVideoLayout.setFirstFrameRenderCallback(new e6(frameLayout));
        multiMediaEffectVideoLayout.setKeepScreenOn(true);
        h6Var.f142371n = multiMediaEffectVideoLayout;
        return f0Var;
    }
}
