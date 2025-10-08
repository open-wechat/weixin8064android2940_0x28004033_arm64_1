package rr2;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import nd4.b0;
import vd4.p1;
import yc4.v;

/* loaded from: classes12.dex */
public final class f implements or2.g {

    /* renamed from: a, reason: collision with root package name */
    public final TextureRegistry f348729a;

    /* renamed from: b, reason: collision with root package name */
    public final String f348730b;

    /* renamed from: c, reason: collision with root package name */
    public final t0.f f348731c;

    /* renamed from: d, reason: collision with root package name */
    public final List f348732d;

    /* renamed from: e, reason: collision with root package name */
    public or2.f f348733e;

    /* renamed from: f, reason: collision with root package name */
    public or2.f f348734f;

    public f(TextureRegistry registry) {
        o.g(registry, "registry");
        this.f348729a = registry;
        this.f348730b = "MicroMsg.FlutterTextureMgr";
        this.f348731c = new t0.f();
        this.f348732d = new ArrayList();
        if (b0.f310386c) {
            m2.j("MicroMsg.FlutterTextureMgr", hashCode() + " offer surface use create", null);
            a aVarA = a();
            this.f348733e = new or2.f(aVarA.f348719a, aVarA.f348720b, new or2.h(aVarA.f348721c.f366729d), 0, 0);
            a aVarA2 = a();
            or2.h hVar = new or2.h(aVarA2.f348721c.f366729d);
            or2.f fVar = new or2.f(aVarA2.f348719a, aVarA2.f348720b, hVar, 0, 0);
            this.f348734f = fVar;
            or2.f fVar2 = this.f348733e;
            or2.h hVar2 = fVar2 != null ? fVar2.f321497c : null;
            if (hVar2 != null) {
                hVar2.f321503f = new d(fVar2);
            }
            hVar.f321503f = new e(fVar);
            p1 p1Var = v.fa().E;
            if (p1Var == null) {
                return;
            }
            p1Var.f381108v = this;
        }
    }

    public final a a() {
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = this.f348729a.createSurfaceTexture();
        o.f(surfaceTextureEntryCreateSurfaceTexture, "createSurfaceTexture(...)");
        SurfaceTexture surfaceTexture = surfaceTextureEntryCreateSurfaceTexture.surfaceTexture();
        o.f(surfaceTexture, "surfaceTexture(...)");
        return new a(surfaceTextureEntryCreateSurfaceTexture.id(), surfaceTextureEntryCreateSurfaceTexture, new tr2.c(surfaceTexture), 0, 0, 0, 56, null);
    }

    public final void b(m flutterVoipMgr) {
        o.g(flutterVoipMgr, "flutterVoipMgr");
        String str = this.f348730b;
        m2.j(str, "warm up", null);
        t0.f fVar = this.f348731c;
        if (fVar.e() >= 2) {
            m2.j(str, "texturePool size >= 2, skip warm up", null);
            return;
        }
        a aVarA = a();
        long j16 = aVarA.f348719a;
        fVar.d(j16, aVarA);
        StringBuilder sb6 = new StringBuilder("create flutter texture: ");
        sb6.append(j16);
        sb6.append(", surfaceTexture:");
        tr2.c surfaceTexture = aVarA.f348721c;
        sb6.append(surfaceTexture.f366729d);
        m2.j(str, sb6.toString(), null);
        o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.FlutterVoipMgr", "addCameraRenderSurfaceTexture " + surfaceTexture.f366729d, null);
        flutterVoipMgr.f348756z1 = surfaceTexture;
        flutterVoipMgr.f348754x1 = false;
        flutterVoipMgr.E0();
        surfaceTexture.f366731f = new b(aVarA);
        m2.j(str, "warm up local camera texture", null);
        a aVarA2 = a();
        fVar.d(aVarA2.f348719a, aVarA2);
        tr2.c surfaceTexture2 = aVarA2.f348721c;
        o.g(surfaceTexture2, "surfaceTexture");
        m2.j("MicroMsg.FlutterVoipMgr", "addCameraRenderSurfaceTexture " + surfaceTexture2.f366729d, null);
        flutterVoipMgr.A1 = surfaceTexture2;
        flutterVoipMgr.f348755y1 = false;
        flutterVoipMgr.E0();
        surfaceTexture2.f366731f = new c(aVarA2);
        m2.j(str, "warm up remote camera texture", null);
    }
}
