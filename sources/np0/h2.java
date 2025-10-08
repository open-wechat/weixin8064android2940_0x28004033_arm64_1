package np0;

import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.voice.MCVoiceInputLayout;

/* loaded from: classes6.dex */
public final class h2 implements ho0.p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f313123a;

    public h2(j2 j2Var) {
        this.f313123a = j2Var;
    }

    public void a(float[] waveArray, float f16) {
        MCVoiceInputLayout narrationLayout$plugin_mj_template_release;
        pq0.e eVar;
        kotlin.jvm.internal.o.g(waveArray, "waveArray");
        j2 j2Var = this.f313123a;
        pq0.a0 a0VarT4 = j2Var.t4();
        if (a0VarT4 != null && (eVar = a0VarT4.I) != null) {
            eVar.f329805c = waveArray;
        }
        d dVar = (d) j2Var.f65158w;
        if (dVar == null || (narrationLayout$plugin_mj_template_release = dVar.getNarrationLayout$plugin_mj_template_release()) == null) {
            return;
        }
        vq0.g gVar = narrationLayout$plugin_mj_template_release.A;
        vq0.f fVar = gVar.f385406d;
        vq0.f fVar2 = vq0.f.PRESS;
        if (fVar == fVar2) {
            vq0.i iVar = gVar.f385405c;
            iVar.getClass();
            iVar.f385427q = Math.max(Math.min(f16, 1.0f), 0.0f);
            gVar.invalidateSelf();
        }
        vq0.g gVar2 = narrationLayout$plugin_mj_template_release.B;
        if (gVar2.f385406d == fVar2) {
            vq0.i iVar2 = gVar2.f385405c;
            iVar2.getClass();
            iVar2.f385427q = Math.max(Math.min(f16, 1.0f), 0.0f);
            gVar2.invalidateSelf();
        }
    }
}
