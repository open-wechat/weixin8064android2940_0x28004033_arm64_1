package com.tencent.mm.plugin.mv.ui.uic;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.music.ui.view.MusicMainSeekBar;
import com.tencent.mm.plugin.mv.ui.view.MusicMvLyricPreludeView;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dl.hk;
import dl.ik;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.i72;

/* loaded from: classes9.dex */
public final class MusicMvSongInfoUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public i72 f142184d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.mv.ui.view.i f142185e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f142186f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f142187g;

    /* renamed from: h, reason: collision with root package name */
    public View f142188h;

    /* renamed from: i, reason: collision with root package name */
    public long f142189i;

    /* renamed from: m, reason: collision with root package name */
    public long f142190m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f142191n;

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.plugin.music.player.base.k f142192o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f142193p;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f142194q;

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f142195r;

    /* renamed from: s, reason: collision with root package name */
    public final HashMap f142196s;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f142197t;

    /* renamed from: u, reason: collision with root package name */
    public final IListener f142198u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvSongInfoUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        new HashMap();
        this.f142192o = new t7(this, activity);
        this.f142193p = new HashMap();
        this.f142194q = new HashMap();
        this.f142195r = new HashMap();
        this.f142196s = new HashMap();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f142197t = new IListener<MusicCheckErrorEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvSongInfoUIC$musicCheckErrorListener$1
            {
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicCheckErrorEvent event = (MusicCheckErrorEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvSongInfoUIC", "musicCheckErrorListener check error", null);
                hk hkVar = event.f51856g;
                if (hkVar.f213042a == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMvSongInfoUIC", "musicCheckErrorListener, must has error.", null);
                    return false;
                }
                String string = !x8.K0(hkVar.f213043b) ? hkVar.f213043b : activity.getString(R.string.h4e);
                kotlin.jvm.internal.o.d(string);
                MusicMvSongInfoUIC musicMvSongInfoUIC = this;
                musicMvSongInfoUIC.f142186f = tw4.e1.x(musicMvSongInfoUIC.getContext(), string, "", musicMvSongInfoUIC.getContext().getString(R.string.f46425vi), new u7(musicMvSongInfoUIC));
                return true;
            }
        };
        this.f142198u = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvSongInfoUIC$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                xa3.u uVar;
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("MusicPlayerEvent, action:");
                ik ikVar = event.f51857g;
                sb6.append(ikVar.f213155a);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvSongInfoUIC", sb6.toString(), null);
                AppCompatActivity activity2 = activity;
                kotlin.jvm.internal.o.g(activity2, "activity");
                d05.z zVar = d05.z.f207384a;
                if (!((n0) zVar.a(activity2).a(n0.class)).E3(ikVar.f213156b)) {
                    return false;
                }
                int i16 = ikVar.f213155a;
                if (i16 == 0) {
                    d74.c cVar = ((MusicMvMainUIC) zVar.a(activity2).a(MusicMvMainUIC.class)).f142168p;
                    if (cVar == null) {
                        return false;
                    }
                    ((MultiMediaEffectVideoLayout) cVar).f();
                    return false;
                }
                MusicMvSongInfoUIC musicMvSongInfoUIC = this;
                if (i16 == 1) {
                    d74.c cVar2 = ((MusicMvMainUIC) zVar.a(activity2).a(MusicMvMainUIC.class)).f142168p;
                    if (cVar2 != null) {
                        ((MultiMediaEffectVideoLayout) cVar2).c();
                    }
                    musicMvSongInfoUIC.D3();
                    musicMvSongInfoUIC.E3();
                    musicMvSongInfoUIC.G3();
                    return false;
                }
                if (i16 != 2 && i16 != 3 && i16 != 4) {
                    if (i16 != 7) {
                        return false;
                    }
                    MusicMvSongInfoUIC.B3(musicMvSongInfoUIC, musicMvSongInfoUIC.f142188h);
                    return false;
                }
                d74.c cVar3 = ((MusicMvMainUIC) zVar.a(activity2).a(MusicMvMainUIC.class)).f142168p;
                if (cVar3 != null) {
                    ((MultiMediaEffectVideoLayout) cVar3).a();
                }
                MusicMvMainUIC musicMvMainUIC = (MusicMvMainUIC) zVar.a(activity2).a(MusicMvMainUIC.class);
                db3.e eVar = (db3.e) ph5.n0.Y(musicMvMainUIC.f142162g, musicMvMainUIC.f142167o);
                if (eVar != null && (uVar = eVar.f209781d) != null) {
                    uVar.f421987x++;
                }
                musicMvSongInfoUIC.I3();
                musicMvSongInfoUIC.J3();
                musicMvSongInfoUIC.C3();
                return false;
            }
        };
    }

    public static final void B3(MusicMvSongInfoUIC musicMvSongInfoUIC, View view) {
        View viewFindViewById;
        View viewFindViewById2;
        musicMvSongInfoUIC.getClass();
        y50.o0 o0Var = (y50.o0) bv4.n0.c(y50.o0.class);
        iv0.r rVarB = iv0.m.b();
        String str = rVarB != null ? rVarB.P : null;
        ((x50.i0) o0Var).getClass();
        Integer num = (Integer) ea3.c.f220027d.get(str);
        if (num != null && num.intValue() == 2) {
            y50.o0 o0Var2 = (y50.o0) bv4.n0.c(y50.o0.class);
            iv0.r rVarB2 = iv0.m.b();
            String str2 = rVarB2 != null ? rVarB2.P : null;
            ((x50.i0) o0Var2).getClass();
            if (kotlin.jvm.internal.o.b((Boolean) ea3.c.f220028e.get(str2), Boolean.TRUE)) {
                ((x50.c0) ((y50.h0) bv4.n0.c(y50.h0.class))).getClass();
                da3.b1.f209430b.f209446u = true;
                if ((view != null ? view.findViewById(R.id.ojy) : null) == null) {
                    return;
                }
                int width = 0;
                if (!musicMvSongInfoUIC.f142191n) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(150L);
                    int width2 = (view == null || (viewFindViewById2 = view.findViewById(R.id.ojy)) == null) ? 0 : viewFindViewById2.getWidth();
                    if (view != null && (viewFindViewById = view.findViewById(R.id.ojz)) != null) {
                        width = viewFindViewById.getWidth();
                    }
                    valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat.addUpdateListener(new v7(width2, width, view));
                    valueAnimatorOfFloat.addListener(new w7(view, musicMvSongInfoUIC));
                    valueAnimatorOfFloat.start();
                    return;
                }
                View viewFindViewById3 = view != null ? view.findViewById(R.id.gsl) : null;
                if (viewFindViewById3 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    View view2 = viewFindViewById3;
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "showLongTryListen", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "showLongTryListen", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById4 = view != null ? view.findViewById(R.id.gsl) : null;
                if (viewFindViewById4 == null) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                View view3 = viewFindViewById4;
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "showLongTryListen", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById4.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "showLongTryListen", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
    }

    public final void C3() {
        Collection collectionValues = this.f142194q.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = (RecyclerView) ((WeakReference) it.next()).get();
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
        }
        Collection<WeakReference> collectionValues2 = this.f142195r.values();
        kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
        for (WeakReference weakReference : collectionValues2) {
            MusicMvLyricPreludeView musicMvLyricPreludeView = (MusicMvLyricPreludeView) weakReference.get();
            if (musicMvLyricPreludeView != null) {
                musicMvLyricPreludeView.setVisibility(4);
            }
            MusicMvLyricPreludeView musicMvLyricPreludeView2 = (MusicMvLyricPreludeView) weakReference.get();
            if (musicMvLyricPreludeView2 != null) {
                musicMvLyricPreludeView2.c();
            }
        }
    }

    public final void D3() {
        Collection collectionValues = this.f142196s.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            WeImageView weImageView = (WeImageView) ((WeakReference) it.next()).get();
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
        }
    }

    public final void E3() {
        Collection collectionValues = this.f142193p.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            MusicMainSeekBar musicMainSeekBar = (MusicMainSeekBar) ((WeakReference) it.next()).get();
            if (musicMainSeekBar != null) {
                musicMainSeekBar.setVisibility(8);
            }
        }
    }

    public final void F3() {
        View view = this.f142188h;
        if (view != null) {
            View viewFindViewById = view.findViewById(R.id.ojy);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "hideTryListenIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "hideTryListenIcon", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void G3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (!((s1) d05.z.f207384a.a(activity).a(s1.class)).f142609r) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            if (!((s1) d05.z.f207384a.a(activity2).a(s1.class)).f142616y) {
                Collection collectionValues = this.f142194q.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    RecyclerView recyclerView = (RecyclerView) ((WeakReference) it.next()).get();
                    if (recyclerView != null) {
                        recyclerView.setVisibility(0);
                    }
                }
            }
        }
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        if (((s1) d05.z.f207384a.a(activity3).a(s1.class)).f142616y) {
            Collection<WeakReference> collectionValues2 = this.f142195r.values();
            kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
            for (WeakReference weakReference : collectionValues2) {
                MusicMvLyricPreludeView musicMvLyricPreludeView = (MusicMvLyricPreludeView) weakReference.get();
                if (musicMvLyricPreludeView != null) {
                    musicMvLyricPreludeView.setVisibility(0);
                }
                MusicMvLyricPreludeView musicMvLyricPreludeView2 = (MusicMvLyricPreludeView) weakReference.get();
                if (musicMvLyricPreludeView2 != null) {
                    musicMvLyricPreludeView2.d();
                }
            }
        }
    }

    public final void I3() {
        Collection collectionValues = this.f142196s.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            WeImageView weImageView = (WeImageView) ((WeakReference) it.next()).get();
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
        }
    }

    public final void J3() {
        Collection collectionValues = this.f142193p.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            MusicMainSeekBar musicMainSeekBar = (MusicMainSeekBar) ((WeakReference) it.next()).get();
            if (musicMainSeekBar != null) {
                musicMainSeekBar.setVisibility(0);
            }
        }
    }

    public final void K3(View view) {
        y50.o0 o0Var = (y50.o0) bv4.n0.c(y50.o0.class);
        iv0.r rVarB = iv0.m.b();
        String str = rVarB != null ? rVarB.P : null;
        ((x50.i0) o0Var).getClass();
        Integer num = (Integer) ea3.c.f220027d.get(str);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        if ((num != null && num.intValue() == 2) || n0Var.f142509z == 2) {
            View viewFindViewById = view.findViewById(R.id.ojy);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "showTryListenIcon", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC", "showTryListenIcon", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f142187g = true;
            if (js4.b.e(is4.a.n(getContext())) >= 6) {
                View viewFindViewById2 = view.findViewById(R.id.gsl);
                TextView textView = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
                if (textView != null) {
                    textView.setText(getActivity().getString(R.string.h5l));
                }
                View viewFindViewById3 = view.findViewById(R.id.gsm);
                TextView textView2 = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
                if (textView2 != null) {
                    textView2.setText(getActivity().getString(R.string.h5l));
                }
            }
            y50.o0 o0Var2 = (y50.o0) bv4.n0.c(y50.o0.class);
            iv0.r rVarB2 = iv0.m.b();
            String str2 = rVarB2 != null ? rVarB2.P : null;
            ((x50.i0) o0Var2).getClass();
            kotlin.jvm.internal.o.b((Boolean) ea3.c.f220028e.get(str2), Boolean.TRUE);
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            if (((n0) zVar.a(activity2).a(n0.class)).f142506w) {
                view.post(new x7(this, view));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            View contentView = ((e1) d05.z.f207384a.a(activity).a(e1.class)).f142294g.getContentView();
            if (contentView == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvTipsPopupWindow", "setVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(contentView, "com/tencent/mm/plugin/mv/ui/view/MusicMvTipsPopupWindow", "setVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvSongInfoUIC", "onCreate", null);
        this.f142197t.alive();
        this.f142198u.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f142186f;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        this.f142197t.dead();
        this.f142198u.dead();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((e1) d05.z.f207384a.a(activity).a(e1.class)).f142294g.a();
        ca3.t.g().f(this.f142192o);
        ((x50.i0) ((y50.o0) bv4.n0.c(y50.o0.class))).getClass();
        ea3.c.f220029f = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        ca3.t.g().f(this.f142192o);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        ca3.t tVarG = ca3.t.g();
        com.tencent.mm.plugin.music.player.base.k kVar = this.f142192o;
        ja3.b bVar = (ja3.b) tVarG.a();
        if (kVar == null) {
            bVar.getClass();
            return;
        }
        LinkedList linkedList = bVar.f278928j;
        if (linkedList.contains(kVar)) {
            return;
        }
        linkedList.add(kVar);
    }
}
