package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.pigeon.finder.FinderFlutterParamKey;
import com.tencent.pigeon.finder.FinderTingEntryType;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class b80 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f125828d;

    /* renamed from: e, reason: collision with root package name */
    public Object f125829e;

    /* renamed from: f, reason: collision with root package name */
    public int f125830f;

    /* renamed from: g, reason: collision with root package name */
    public int f125831g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f80 f125832h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WeakReference f125833i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f125834m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ w70 f125835n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f125836o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f125837p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b80(f80 f80Var, WeakReference weakReference, c75.s0 s0Var, w70 w70Var, BaseFinderFeed baseFinderFeed, FrameLayout frameLayout, Continuation continuation) {
        super(2, continuation);
        this.f125832h = f80Var;
        this.f125833i = weakReference;
        this.f125834m = s0Var;
        this.f125835n = w70Var;
        this.f125836o = baseFinderFeed;
        this.f125837p = frameLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b80(this.f125832h, this.f125833i, this.f125834m, this.f125835n, this.f125836o, this.f125837p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b80) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        f80 f80Var;
        Object objAa;
        FrameLayout frameLayout;
        String str;
        w65.d dVarI3;
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f125831g;
        w70 w70Var = this.f125835n;
        BaseFinderFeed baseFinderFeed = this.f125836o;
        f80 f80Var2 = this.f125832h;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            f80Var2.f126327n = new il2.a(new WeakReference(this.f125833i.get()));
            FrameLayout frameLayout2 = new FrameLayout(f80Var2.getContext());
            frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            if (f80Var2.f126323g == null) {
                c75.s0 s0Var = this.f125834m;
                Context context2 = s0Var.itemView.getContext();
                if (context2 != null) {
                    d05.z zVar = d05.z.f207384a;
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    dVarI3 = ((f4) zVar.a((AppCompatActivity) context2).a(f4.class)).I3(f80Var2.getFragment(), w70Var.f128163a, s0Var);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderTingEntryUIC", "\u65e0\u6cd5\u83b7\u53d6\u6709\u6548 Context", null);
                    dVarI3 = null;
                }
                f80Var2.f126324h = new bd(dVarI3);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strC3 = f80Var2.C3(baseFinderFeed.getItemId());
            AppCompatActivity context3 = f80Var2.getActivity();
            kotlin.jvm.internal.o.g(context3, "context");
            jz jzVar = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context3).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            int i18 = baseFinderFeed.getEnhanceFromEventType() == 16 ? 1 : 0;
            if (i18 != 0) {
                StringBuilder sb6 = new StringBuilder("[TeenagerRest] show teenager rest feed. feedid:");
                sb6.append(strC3);
                sb6.append(", commentScene:");
                sb6.append(al2VarJ3 != null ? new Integer(al2VarJ3.getInteger(5)) : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingEntryUIC", sb6.toString(), null);
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.TING_ENTRY_TYPE.getRaw()), new Integer(FinderTingEntryType.REST.getRaw()));
                String strValueOf = String.valueOf(FinderFlutterParamKey.TING_ENTRY_TEENAGER_REST_WATCHED_MINUTES.getRaw());
                com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
                linkedHashMap.put(strValueOf, ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f118968bd).getValue()).p());
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.FEED_ID.getRaw()), strC3);
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.COMMENT_SCENE.getRaw()), new Integer(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
                String strValueOf2 = String.valueOf(FinderFlutterParamKey.FINDER_CONTEXT_ID.getRaw());
                Object string = al2VarJ3 != null ? al2VarJ3.getString(1) : null;
                if (string == null) {
                    string = new Integer(0);
                }
                linkedHashMap.put(strValueOf2, string);
                String strValueOf3 = String.valueOf(FinderFlutterParamKey.FINDER_TAB_CONTEXT_ID.getRaw());
                Object string2 = al2VarJ3 != null ? al2VarJ3.getString(2) : null;
                if (string2 == null) {
                    string2 = new Integer(0);
                }
                linkedHashMap.put(strValueOf3, string2);
            } else {
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.TING_ENTRY_TYPE.getRaw()), new Integer(FinderTingEntryType.SLEEP.getRaw()));
            }
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.service.v4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            androidx.lifecycle.o lifecycle = f80Var2.getActivity().getLifecycle();
            kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
            il2.a aVar2 = f80Var2.f126327n;
            kotlin.jvm.internal.o.e(aVar2, "null cannot be cast to non-null type io.flutter.embedding.engine.plugins.FlutterPlugin");
            List listC = ph5.b0.c(aVar2);
            this.f125828d = frameLayout2;
            this.f125829e = strC3;
            this.f125830f = i18;
            this.f125831g = 1;
            i16 = i18;
            f80Var = f80Var2;
            objAa = ((com.tencent.mm.plugin.finder.service.v4) mVarC).aa(frameLayout2, lifecycle, "tingEntry", (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : listC, (8 & 32) != 0 ? null : linkedHashMap, this);
            if (objAa == aVar) {
                return aVar;
            }
            frameLayout = frameLayout2;
            str = strC3;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i19 = this.f125830f;
            str = (String) this.f125829e;
            frameLayout = (FrameLayout) this.f125828d;
            ResultKt.throwOnFailure(obj);
            i16 = i19;
            f80Var = f80Var2;
            objAa = obj;
        }
        f80Var.f126323g = (bd0.r1) objAa;
        FrameLayout frameLayout3 = this.f125837p;
        frameLayout3.setVisibility(0);
        frameLayout3.removeAllViews();
        frameLayout3.addView(frameLayout);
        bd bdVar = f80Var.f126324h;
        if (bdVar != null) {
            bdVar.b(true);
        }
        bd bdVar2 = f80Var.f126324h;
        if (bdVar2 != null) {
            bdVar2.c(0.0f);
        }
        bd bdVar3 = f80Var.f126324h;
        if (bdVar3 != null) {
            bdVar3.b(false);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingEntryUIC", "realPopupFlutterSurvey, feedId = " + str, null);
        fk2.x1.j(fk2.x1.f230685a, this.f125837p, "listen_page_thumbnail", "view_exp", true, f80Var.D3(baseFinderFeed), null, 32, null);
        if (i16 != 0 && !w70Var.f128165c && (context = frameLayout3.getContext()) != null) {
            j42.o0.c(context, qq1.c.FinderBreakReminder, "page_in", false, ph5.b1.d(new oh5.l("feed_id", str)), 4, null);
        }
        w70 w70VarJ3 = f80Var.J3(baseFinderFeed);
        if (w70VarJ3 != null) {
            w70VarJ3.f128165c = false;
        }
        return oh5.f0.f319900a;
    }
}
