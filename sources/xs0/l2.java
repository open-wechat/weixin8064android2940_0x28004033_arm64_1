package xs0;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.api.MJTemplateSession;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mj_template.sns.compose.widget.b7;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.view.FinderTemplateClipMusicPickerComponentLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import js0.m7;
import js0.p4;
import kotlin.coroutines.Continuation;
import wq4.bb2;
import wq4.gm6;

/* loaded from: classes6.dex */
public final class l2 extends b2 {
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f427411J;
    public final oh5.g K;
    public final String L;
    public final int M;
    public final int N;
    public final b7 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.I = oh5.h.a(k2.f427407d);
        oh5.i iVar = oh5.i.f319905f;
        this.f427411J = oh5.h.b(iVar, new f2(this));
        this.K = oh5.h.b(iVar, new g2(this));
        this.L = "channels";
        this.M = 1800;
        this.N = activity.getIntent().getIntExtra("KEY_POST_ENTERSCENE", 0);
        this.P = new h2();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object v4(xs0.l2 r22, ls0.b0 r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.l2.v4(xs0.l2, ls0.b0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // xs0.b2
    public Object F3(String str, Continuation continuation) {
        return ys0.o.f439136a.b(str, 2, continuation);
    }

    @Override // xs0.b2
    public Object G3(Continuation continuation) {
        return ys0.o.f439136a.c(0, "cache_key_finder_album", continuation);
    }

    @Override // xs0.b2
    public os0.e K3() {
        return new e2();
    }

    @Override // xs0.b2
    public os0.h L3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).W3();
        int i16 = this.N;
        String str = 60 == i16 || 61 == i16 ? "RedPacketTemplateRecommendv2" : "TemplateRecommendv2";
        ps0.o oVar = ps0.o.f330478a;
        List listE = oVar.e();
        boolean zA = oVar.a();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(oVar.e());
        a aVarO3 = O3();
        if (aVarO3 != null) {
            arrayList.add(aVarO3.f427283a);
        }
        return new os0.h(str, false, true, -1, false, listE, 0, zA, arrayList, oVar.b());
    }

    @Override // xs0.b2
    public TemplateClipMusicPickerComponentLayout M3() {
        return new FinderTemplateClipMusicPickerComponentLayout(getContext(), null);
    }

    @Override // xs0.b2
    public EditorAudioView.a N3() {
        return new fb4.c(new Bundle(), com.tencent.mm.plugin.vlog.model.i0.f165543f);
    }

    @Override // xs0.b2
    public a O3() {
        MJTemplateSession mJTemplateSession = (MJTemplateSession) this.f427411J.getValue();
        if (mJTemplateSession == null) {
            return null;
        }
        String id6 = ((gm6) ((oh5.n) mJTemplateSession.f65661f).getValue()).f400051d;
        kotlin.jvm.internal.o.f(id6, "id");
        return new a(id6, mJTemplateSession.f65660e);
    }

    @Override // xs0.b2
    public Object P3(Continuation continuation) {
        return ps0.o.f330478a.f(continuation);
    }

    @Override // xs0.b2
    public b Q3() {
        oh5.g gVar = this.K;
        if (((bb2) gVar.getValue()) == null && !getIntent().hasExtra("KEY_FINDER_POST_MUSIC_FEEDID")) {
            return null;
        }
        bb2 bb2Var = (bb2) gVar.getValue();
        String string = bb2Var != null ? bb2Var.getString(12) : null;
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_POST_MUSIC_FEEDID");
        if (string == null || string.length() == 0) {
            if (stringExtra == null || stringExtra.length() == 0) {
                return null;
            }
        }
        return new b(string, stringExtra);
    }

    @Override // xs0.b2
    public String R3() {
        return this.L;
    }

    @Override // xs0.b2
    public int S3() {
        return this.M;
    }

    @Override // xs0.b2
    public b7 U3() {
        return this.P;
    }

    @Override // xs0.b2
    public es0.c V3() {
        return null;
    }

    @Override // xs0.b2
    public com.tencent.mm.mj_template.sns.compose.widget.t0 W3() {
        return null;
    }

    @Override // xs0.b2
    public boolean Y3() {
        return ((Boolean) ((oh5.n) this.I).getValue()).booleanValue();
    }

    @Override // xs0.b2
    public boolean c4() {
        return false;
    }

    @Override // xs0.b2
    public boolean d4() {
        int i16 = this.N;
        return true ^ (60 == i16 || 61 == i16);
    }

    @Override // xs0.b2
    public void e4(Throwable th6) {
    }

    @Override // xs0.b2
    public void f4(Throwable th6, String musicId) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new p4(m7Var, musicId, null), 3, null);
    }

    @Override // xs0.b2
    public void g4(kk3.o0 launchType) {
        kotlin.jvm.internal.o.g(launchType, "launchType");
    }

    @Override // xs0.b2
    public void i4(String templateId, int i16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
        j5 j5VarA = j5.f65901m.a(templateId);
        ((js0.o0) k0Var).fa(templateId, i16, j5VarA != null ? j5VarA.f65908i : null);
    }

    @Override // xs0.b2
    public void k4(ls0.b0 exportInfoHolder) {
        kotlin.jvm.internal.o.g(exportInfoHolder, "exportInfoHolder");
        kotlinx.coroutines.l.d(getMainScope(), null, null, new i2(this, exportInfoHolder, null), 3, null);
    }

    @Override // xs0.b2
    public void l4() {
        ys0.o.f439136a.f(0, "cache_key_finder_album");
    }

    @Override // xs0.b2
    public void q4(ArrayList mediaList) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        int size = mediaList.size();
        if (mediaList.isEmpty()) {
            i16 = 0;
        } else {
            Iterator it = mediaList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if ((((GalleryItem$MediaItem) it.next()).getType() == 1) && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        if (mediaList.isEmpty()) {
            i17 = 0;
        } else {
            Iterator it5 = mediaList.iterator();
            i17 = 0;
            while (it5.hasNext()) {
                if ((((GalleryItem$MediaItem) it5.next()).getType() == 2) && (i17 = i17 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.x1(m7Var, size, i16, i17, null), 3, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map mapDa = m7Var.da();
        mapDa.put("in_time", Long.valueOf(jCurrentTimeMillis));
        mapDa.put("page_name", "MJPublisherMovieTemplateUI");
        mapDa.put("page_id", "30100");
        mapDa.put("view_id", "30100");
        ((kq1.a) vVar).Qb("page_in", null, mapDa, 6, false);
    }
}
