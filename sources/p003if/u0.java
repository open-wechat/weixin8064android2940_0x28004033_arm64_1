package p003if;

import af.m0;
import c71.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Locale;
import kf.b;
import kf.c;
import kf.f;
import m71.d;
import m71.e;
import org.json.JSONException;
import org.json.JSONObject;
import t81.b0;
import t81.d0;
import t81.g0;
import t81.q0;
import t81.z;
import w81.a;

/* loaded from: classes8.dex */
public class u0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f269727a;

    public u0(f fVar) {
        this.f269727a = fVar;
    }

    @Override // kf.c
    public void a(String str, int i16, int i17) throws JSONException {
        f fVar = this.f269727a;
        m2.s(fVar.B(), "send video error event, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (fVar.U()) {
            b0 b0Var = (b0) fVar.f269647i;
            b0Var.k();
            x3.h(new d0(b0Var));
            try {
                JSONObject jSONObjectB = b0Var.b();
                jSONObjectB.put("errMsg", String.format(Locale.US, "%s(%d,%d)", str, Integer.valueOf(i16), Integer.valueOf(i17)));
                b0Var.a(new g0(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "OnXWebVideoError fail", e16);
            }
            b0Var.c(true);
            m0 m0Var = b0Var.f362280i;
            if (m0Var != null) {
                m0Var.a();
            }
        }
        b bVar = fVar.f269655q;
        if (bVar != null) {
            e eVar = fVar.f269646h;
            z zVar = (z) bVar;
            f fVarB = zVar.b();
            a aVar = zVar.f362352c;
            aVar.getClass();
            if (eVar != null && fVarB != null) {
                q0 q0Var = (q0) fVarB;
                q0Var.a(1234L, 65L, 1L, false);
                m2.j("MicroMsg.SameLayer.AppBrandVideoProfileReport", "onMediaPlayerVideoError, what:%s, extra:%s, msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (x1.c(eVar)) {
                    q0Var.a(1234L, 75L, 1L, false);
                } else if (aVar.b(eVar)) {
                    q0Var.a(1234L, 109L, 1L, false);
                } else if (x1.d(eVar)) {
                    q0Var.a(1234L, 70L, 1L, false);
                }
                if (!x1.d(eVar)) {
                    d dVarA = aVar.a(i16, i17);
                    if (dVarA != null) {
                        switch (dVarA.ordinal()) {
                            case 0:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 125L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 116L, 1L, false);
                                    break;
                                }
                                break;
                            case 1:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 126L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 117L, 1L, false);
                                    break;
                                }
                                break;
                            case 2:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 127L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 118L, 1L, false);
                                    break;
                                }
                                break;
                            case 3:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 128L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 119L, 1L, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 129L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 120L, 1L, false);
                                    break;
                                }
                                break;
                            case 5:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 130L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 121L, 1L, false);
                                    break;
                                }
                                break;
                            case 6:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 131L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 122L, 1L, false);
                                    break;
                                }
                                break;
                            case 7:
                                if (!x1.c(eVar)) {
                                    if (aVar.b(eVar)) {
                                        q0Var.a(1234L, 132L, 1L, false);
                                        break;
                                    }
                                } else {
                                    q0Var.a(1234L, 123L, 1L, false);
                                    break;
                                }
                                break;
                        }
                    }
                } else if (!x8.K0(str)) {
                    if (str.equalsIgnoreCase("MEDIA_ERR_NETWORK")) {
                        q0Var.a(1234L, 72L, 1L, false);
                    } else if (str.equalsIgnoreCase("MEDIA_ERR_DECODE")) {
                        q0Var.a(1234L, 73L, 1L, false);
                    } else if (str.equalsIgnoreCase("MEDIA_ERR_SRC_NOT_SUPPORTED")) {
                        q0Var.a(1234L, 71L, 1L, false);
                    } else {
                        q0Var.a(1234L, 74L, 1L, false);
                    }
                }
                w81.c cVar = aVar.f389792a;
                cVar.f389808o = i16;
                cVar.f389809p = i17;
                cVar.f389810q = str;
            }
        }
        if (fVar.f269651o != null) {
            if (!x1.d(fVar.f269646h)) {
                ((q0) fVar.f269651o).a(928L, 42L, 1L, false);
            } else if (i16 == -1024) {
                ((q0) fVar.f269651o).a(928L, -i17, 1L, false);
                ((q0) fVar.f269651o).a(928L, 0L, 1L, false);
            } else {
                ((q0) fVar.f269651o).a(928L, 41L, 1L, false);
            }
        }
        fVar.W();
    }
}
