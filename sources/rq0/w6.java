package rq0;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Storyline;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class w6 extends ao0.p {
    public View A;
    public View B;
    public po0.l C;
    public SoundTrackPanel D;
    public final oh5.g E;
    public final oh5.g F;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f348453w;

    /* renamed from: x, reason: collision with root package name */
    public View f348454x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f348455y;

    /* renamed from: z, reason: collision with root package name */
    public View f348456z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.E = oh5.h.a(new o6(this));
        this.F = oh5.h.a(new e6(this));
    }

    public final po0.l O3() {
        MJTime mJTimeL;
        MJAssetInfo mJAssetInfo;
        po0.l lVar = this.C;
        if (lVar == null) {
            lVar = new po0.l(Q3().m4().f65266m, getContext(), new f6(this));
            ArrayList mediaItems = Q3().D;
            Timeline timelineI4 = L3().i4();
            if (timelineI4 == null || (mJTimeL = timelineI4.l()) == null) {
                mJTimeL = MJTime.ZeroTime;
            }
            kotlin.jvm.internal.o.d(mJTimeL);
            kotlin.jvm.internal.o.g(mediaItems, "mediaItems");
            lo0.a aVar = (lo0.a) ph5.n0.Y(mediaItems, 0);
            xf.c mediaType = (aVar == null || (mJAssetInfo = aVar.f298872a) == null) ? null : mJAssetInfo.getMediaType();
            int i16 = mediaType == null ? -1 : po0.g.f329130a[mediaType.ordinal()];
            if (i16 == 1) {
                po0.q qVar = lVar.f329146a;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = mediaItems.iterator();
                while (it.hasNext()) {
                    lo0.a aVar2 = (lo0.a) it.next();
                    String identifier = aVar2.f298872a.getMediaType() == xf.c.Image ? aVar2.f298872a.getIdentifier() : null;
                    if (identifier != null) {
                        arrayList2.add(identifier);
                    }
                }
                arrayList.addAll(arrayList2);
                po0.q.f(qVar, "", arrayList, 0L, 0L, false, 16, null);
            } else if (i16 != 2) {
                po0.q.f(lVar.f329146a, "", new ArrayList(), 0L, 0L, false, 16, null);
            } else {
                po0.q qVar2 = lVar.f329146a;
                String identifier2 = aVar.f298872a.getIdentifier();
                kotlin.jvm.internal.o.f(identifier2, "getIdentifier(...)");
                po0.q.f(qVar2, identifier2, new ArrayList(), 0L, (long) mJTimeL.toMilliseconds(), false, 16, null);
            }
            lVar.f329152g = new h6(this, lVar);
            lVar.f329153h = new i6(this);
            lVar.f329154i = new j6(lVar, this);
            kotlin.jvm.internal.o.f(bv4.n0.c(m00.k0.class), "getService(...)");
            lVar.f329155j = new k6(!((dz0.a7) ((m00.k0) r2)).Ca(m00.j0.f301607m), null);
        }
        this.C = lVar;
        return lVar;
    }

    public final float P3() {
        pq0.o oVarO;
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var == null || (oVarO = a0Var.o()) == null) {
            return 0.5f;
        }
        return oVarO.z();
    }

    public final c5 Q3() {
        return (c5) ((oh5.n) this.E).getValue();
    }

    public final boolean R3() {
        Timeline timeline;
        Storyline storyline;
        MusicSegment musicSegmentM;
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var == null || (timeline = a0Var.f329772b) == null || (storyline = timeline.f29855a) == null || (musicSegmentM = storyline.m()) == null) {
            return false;
        }
        Boolean boolE1 = Boolean.FALSE;
        Timeline timelineD = musicSegmentM.D();
        if (timelineD != null) {
            boolE1 = MusicSegment.E1(musicSegmentM, timelineD);
        }
        return boolE1.booleanValue();
    }

    public final void S3(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.o oVarG4 = L3().g4(segmentID);
        if (oVarG4 != null) {
            z6 service = (z6) ((oh5.n) this.f8213m).getValue();
            kotlin.jvm.internal.o.g(service, "service");
            oVarG4.f329835r = service;
            kotlinx.coroutines.l.d(getMainScope(), null, null, new n6(oVarG4, this, null), 3, null);
        }
    }

    public final void T3(boolean z16) {
        if (z16) {
            View view = this.f348454x;
            if (view == null) {
                kotlin.jvm.internal.o.o("blankHead");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f348456z;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("rightDivider");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.A;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("removeMusicBtn");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.B;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("blankTail");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view5 = this.f348454x;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("blankHead");
            throw null;
        }
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.f348456z;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("rightDivider");
            throw null;
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view7 = this.A;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("removeMusicBtn");
            throw null;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.B;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("blankTail");
            throw null;
        }
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void U3(AudioCacheInfo audioCacheInfo) {
        String str = audioCacheInfo != null ? audioCacheInfo.f146508t : null;
        if (str == null) {
            X3();
            return;
        }
        TextView textView = this.f348455y;
        if (textView == null) {
            kotlin.jvm.internal.o.o("musicNameTv");
            throw null;
        }
        textView.setText(str);
        TextView textView2 = this.f348455y;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("musicNameTv");
            throw null;
        }
        textView2.requestFocus();
        T3(true);
    }

    public final void V3(kq0.b entrance) {
        kotlin.jvm.internal.o.g(entrance, "entrance");
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var == null) {
            return;
        }
        p5 p5VarE3 = E3();
        String entryType = entrance.f293552d;
        p5VarE3.getClass();
        kotlin.jvm.internal.o.g(entryType, "entryType");
        js0.m7 m7Var = (js0.m7) p5VarE3.O3();
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.p1(m7Var, entryType, null), 3, null);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new r6(this, null), 3, null);
        O3();
        po0.l lVar = this.C;
        if (lVar != null) {
            AudioCacheInfo audioCacheInfo = a0Var.E;
            pq0.a0 a0Var2 = L3().f348262w;
            boolean zY = a0Var2 != null ? a0Var2.y() : false;
            boolean zR3 = R3();
            int i16 = a0Var.F;
            if (!lVar.f329148c) {
                lVar.f329150e = zY;
                lVar.f329149d = audioCacheInfo;
                lVar.f329151f = i16;
                lVar.f329146a.e().n(true, zY);
                com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u uVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) lVar.f329146a.e().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class);
                if (uVar != null) {
                    com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.p(uVar, zR3, false, false, 2, null);
                    if (zR3 && !uVar.g(1)) {
                        uVar.m();
                    }
                }
                lVar.f329146a.setShow(true);
            }
        }
        ((a6) ((oh5.n) this.f8221u).getValue()).O3();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean W3(boolean r9) {
        /*
            r8 = this;
            com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel r0 = r8.D
            if (r0 == 0) goto L7
            r0.d()
        L7:
            r8.X3()
            po0.l r0 = r8.C
            if (r0 == 0) goto L21
            po0.q r0 = r0.f329146a
            com.tencent.mm.mj_publisher.finder.movie_composing.music.MovieComposingMusicPickerComponentLayout r0 = r0.e()
            java.lang.Class<com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u> r1 = com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class
            qj3.b r0 = r0.c(r1)
            com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u r0 = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) r0
            if (r0 == 0) goto L21
            r0.c()
        L21:
            rq0.pb r0 = r8.L3()
            pq0.a0 r0 = r0.f348262w
            if (r0 == 0) goto L31
            boolean r0 = r0.F()
            r1 = 1
            if (r0 != r1) goto L31
            goto L32
        L31:
            r1 = 0
        L32:
            if (r1 == 0) goto L47
            if (r9 == 0) goto L47
            kotlinx.coroutines.x0 r2 = r8.getMainScope()
            r3 = 0
            r4 = 0
            rq0.v6 r5 = new rq0.v6
            r9 = 0
            r5.<init>(r8, r9)
            r6 = 3
            r7 = 0
            kotlinx.coroutines.l.d(r2, r3, r4, r5, r6, r7)
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.w6.W3(boolean):boolean");
    }

    public final void X3() {
        ViewGroup viewGroup = this.f348453w;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        String strR = is4.a.r(viewGroup.getContext(), R.string.lng);
        TextView textView = this.f348455y;
        if (textView == null) {
            kotlin.jvm.internal.o.o("musicNameTv");
            throw null;
        }
        textView.setText(strR);
        TextView textView2 = this.f348455y;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("musicNameTv");
            throw null;
        }
        textView2.requestFocus();
        T3(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002b  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPressed() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel r0 = r4.D
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            boolean r0 = r0.d()
            if (r0 != r2) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L12
            return r2
        L12:
            po0.l r0 = r4.C
            if (r0 == 0) goto L2b
            boolean r3 = r0.f329148c
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            boolean r3 = r0.f329148c
            if (r3 != 0) goto L21
        L1f:
            r0 = r1
            goto L27
        L21:
            po0.q r0 = r0.f329146a
            r0.setShow(r1)
            r0 = r2
        L27:
            if (r0 != r2) goto L2b
            r0 = r2
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 == 0) goto L2f
            return r2
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.w6.onBackPressed():boolean");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ViewGroup viewGroup = this.f348453w;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        viewGroup.setOnClickListener(new l6(this));
        View view = this.A;
        if (view != null) {
            view.setOnClickListener(new m6(this));
        } else {
            kotlin.jvm.internal.o.o("removeMusicBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        po0.l lVar = this.C;
        if (lVar != null) {
            zj3.n.f445315a.b(com.tencent.mm.plugin.vlog.model.i0.f165543f);
            lVar.f329147b.f();
            lVar.f329146a.destroy();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        po0.l lVar = this.C;
        if (lVar == null || !lVar.f329148c) {
            return;
        }
        po0.c0.d(lVar.f329147b, false, null, 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        po0.l lVar = this.C;
        if (lVar == null || !lVar.f329148c) {
            return;
        }
        po0.c0 c0Var = lVar.f329147b;
        kotlinx.coroutines.l.d(c0Var.f329121a, null, null, new po0.x(c0Var, null), 3, null);
    }

    @Override // ao0.p, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        View viewFindViewById = findViewById(R.id.tgh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f348453w = viewGroup;
        View viewFindViewById2 = viewGroup.findViewById(R.id.tag);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f348454x = viewFindViewById2;
        ViewGroup viewGroup2 = this.f348453w;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        View viewFindViewById3 = viewGroup2.findViewById(R.id.u2u);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f348455y = (TextView) viewFindViewById3;
        ViewGroup viewGroup3 = this.f348453w;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        View viewFindViewById4 = viewGroup3.findViewById(R.id.rbu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f348456z = viewFindViewById4;
        ViewGroup viewGroup4 = this.f348453w;
        if (viewGroup4 == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        View viewFindViewById5 = viewGroup4.findViewById(R.id.f40202hw1);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.A = viewFindViewById5;
        ViewGroup viewGroup5 = this.f348453w;
        if (viewGroup5 == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        View viewFindViewById6 = viewGroup5.findViewById(R.id.tah);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.B = viewFindViewById6;
    }
}
