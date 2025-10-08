package jd4;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import yc4.v;

/* loaded from: classes13.dex */
public final class k implements gd4.a {
    public void a(int i16) {
        kd4.b bVar;
        kd4.b bVar2;
        j jVar;
        j jVar2;
        j jVar3;
        j jVar4;
        switch (i16) {
            case 16:
                c cVar = id4.c.f269441a;
                if (cVar != null) {
                    if (cVar.f279371d) {
                        m2.e("MicroMsg.VoIPCameraParamsReport", "camera start preview error", null);
                        long j16 = v.aa().f269437q;
                        HashMap map = cVar.f279370c;
                        kd4.b bVar3 = (kd4.b) map.get("StartPreviewError");
                        if (bVar3 != null) {
                            bVar3.b();
                        } else {
                            bVar3 = new kd4.b();
                            boolean z16 = x8.f182599a;
                            bVar3.d(System.currentTimeMillis() - j16);
                            bVar3.f288537a = "StartPreviewError";
                        }
                        map.put("StartPreviewError", bVar3);
                    }
                    cVar.f279371d = true;
                    long j17 = v.aa().f269437q;
                    HashMap map2 = cVar.f279369b;
                    kd4.b bVar4 = (kd4.b) map2.get("StartPreview");
                    if (bVar4 != null) {
                        bVar4.b();
                    } else {
                        bVar4 = new kd4.b();
                        boolean z17 = x8.f182599a;
                        bVar4.d(System.currentTimeMillis() - j17);
                        bVar4.f288537a = "StartPreview";
                    }
                    map2.put("StartPreview", bVar4);
                    m2.j("MicroMsg.VoIPCameraParamsReport", "start preview", null);
                    break;
                }
                break;
            case 17:
                c cVar2 = id4.c.f269441a;
                if (cVar2 != null) {
                    m2.j("MicroMsg.VoIPCameraParamsReport", "stop preview", null);
                    if (!cVar2.f279371d) {
                        m2.e("MicroMsg.VoIPCameraParamsReport", "camera stop preview error", null);
                        long j18 = v.aa().f269437q;
                        HashMap map3 = cVar2.f279370c;
                        kd4.b bVar5 = (kd4.b) map3.get("StopPreviewError");
                        if (bVar5 != null) {
                            bVar5.b();
                        } else {
                            bVar5 = new kd4.b();
                            boolean z18 = x8.f182599a;
                            bVar5.d(System.currentTimeMillis() - j18);
                            bVar5.f288537a = "StopPreviewError";
                        }
                        map3.put("StopPreviewError", bVar5);
                    }
                    cVar2.f279371d = false;
                    HashMap map4 = cVar2.f279369b;
                    kd4.b bVar6 = (kd4.b) map4.get("StartPreview");
                    if (bVar6 != null) {
                        bVar6.b();
                    }
                    long j19 = v.aa().f269437q;
                    kd4.b bVar7 = (kd4.b) map4.get("StopPreview");
                    if (bVar7 != null) {
                        bVar7.b();
                    } else {
                        bVar7 = new kd4.b();
                        boolean z19 = x8.f182599a;
                        bVar7.d(System.currentTimeMillis() - j19);
                        bVar7.f288537a = "StopPreview";
                    }
                    map4.put("StopPreview", bVar7);
                    break;
                }
                break;
            case 18:
                c cVar3 = id4.c.f269441a;
                if (cVar3 != null) {
                    m2.j("MicroMsg.VoIPCameraParamsReport", "cameraInit", null);
                    long j26 = v.aa().f269437q;
                    HashMap map5 = cVar3.f279369b;
                    kd4.b bVar8 = (kd4.b) map5.get("InitCamera");
                    if (bVar8 == null) {
                        bVar8 = new kd4.b();
                    }
                    boolean z26 = x8.f182599a;
                    bVar8.d(System.currentTimeMillis() - j26);
                    bVar8.f288537a = "InitCamera";
                    map5.put("InitCamera", bVar8);
                    if (cVar3.f279372e == null) {
                        cVar3.f279372e = "InitCamera";
                        break;
                    }
                }
                break;
            case 19:
                c cVar4 = id4.c.f269441a;
                if (cVar4 != null) {
                    m2.j("MicroMsg.VoIPCameraParamsReport", "switchCamera", null);
                    HashMap map6 = cVar4.f279369b;
                    kd4.b bVar9 = (kd4.b) map6.get(cVar4.f279372e);
                    if (bVar9 != null) {
                        bVar9.b();
                    }
                    long j27 = v.aa().f269437q;
                    StringBuilder sb6 = new StringBuilder("SwitchCamera_");
                    a aVar = cVar4.f279368a;
                    sb6.append(aVar != null ? Integer.valueOf(aVar.f279363a) : null);
                    String string = sb6.toString();
                    kd4.b bVar10 = (kd4.b) map6.get(string);
                    if (bVar10 == null) {
                        bVar10 = new kd4.b();
                    }
                    boolean z27 = x8.f182599a;
                    bVar10.d(System.currentTimeMillis() - j27);
                    bVar10.f(string);
                    bVar10.f288546j = "SwitchCamera";
                    a aVar2 = cVar4.f279368a;
                    bVar10.f288543g = String.valueOf(aVar2 != null ? Integer.valueOf(aVar2.f279363a) : null);
                    map6.put(string, bVar10);
                    cVar4.f279372e = string;
                    cVar4.f279375h = string;
                    break;
                }
                break;
            case 21:
                c cVar5 = id4.c.f269441a;
                if (cVar5 != null && (bVar = (kd4.b) cVar5.f279369b.get("StartPreview")) != null) {
                    long j28 = bVar.f288544h;
                    long j29 = cVar5.f279379l;
                    boolean z28 = x8.f182599a;
                    long jCurrentTimeMillis = j29 + (System.currentTimeMillis() - j28);
                    cVar5.f279379l = jCurrentTimeMillis;
                    cVar5.f279379l = jCurrentTimeMillis / 2;
                    m2.j("MicroMsg.VoIPCameraParamsReport", "start preview end cost " + cVar5.f279379l, null);
                    break;
                }
                break;
            case 22:
                c cVar6 = id4.c.f269441a;
                if (cVar6 != null) {
                    m2.j("MicroMsg.VoIPCameraParamsReport", "releaseCamera", null);
                    long j36 = v.aa().f269437q;
                    HashMap map7 = cVar6.f279369b;
                    kd4.b bVar11 = (kd4.b) map7.get("ReleaseCamera");
                    if (bVar11 != null) {
                        bVar11.b();
                    } else {
                        bVar11 = new kd4.b();
                        boolean z29 = x8.f182599a;
                        bVar11.d(System.currentTimeMillis() - j36);
                        bVar11.f288537a = "ReleaseCamera";
                    }
                    map7.put("ReleaseCamera", bVar11);
                    break;
                }
                break;
            case 23:
                e eVar = id4.c.f269442b;
                if (eVar != null) {
                    long j37 = v.aa().f269437q;
                    HashMap map8 = eVar.f279390a;
                    kd4.b bVar12 = (kd4.b) map8.get("EnterFullscreen");
                    if (bVar12 == null) {
                        bVar12 = new kd4.b();
                    }
                    kd4.b bVar13 = (kd4.b) map8.get("EnterMiniScreen");
                    if (bVar13 != null) {
                        bVar13.b();
                    }
                    bVar12.f288537a = "EnterFullscreen";
                    boolean z36 = x8.f182599a;
                    bVar12.d(System.currentTimeMillis() - j37);
                    map8.put("EnterFullscreen", bVar12);
                    eVar.f279392c = "EnterFullscreen";
                    m2.j("MicroMsg.VoIPOpReport", "enterFullscreen", null);
                    break;
                }
                break;
            case 24:
                e eVar2 = id4.c.f269442b;
                if (eVar2 != null) {
                    long j38 = v.aa().f269437q;
                    HashMap map9 = eVar2.f279390a;
                    kd4.b bVar14 = (kd4.b) map9.get("EnterMiniScreen");
                    if (bVar14 == null) {
                        bVar14 = new kd4.b();
                    }
                    kd4.b bVar15 = (kd4.b) map9.get("EnterFullscreen");
                    if (bVar15 != null) {
                        bVar15.b();
                    }
                    bVar14.f288537a = "EnterMiniScreen";
                    boolean z37 = x8.f182599a;
                    bVar14.d(System.currentTimeMillis() - j38);
                    map9.put("EnterMiniScreen", bVar14);
                    eVar2.f279392c = "EnterMiniScreen";
                    m2.j("MicroMsg.VoIPOpReport", "enterMiniScreen", null);
                    break;
                }
                break;
            case 25:
                e eVar3 = id4.c.f269442b;
                if (eVar3 != null) {
                    int i17 = v.aa().f269423c;
                    long j39 = v.aa().f269437q;
                    String str = "RotateDevice_" + i17;
                    HashMap map10 = eVar3.f279390a;
                    kd4.b bVar16 = (kd4.b) map10.get(str);
                    if (bVar16 == null) {
                        bVar16 = new kd4.b();
                    }
                    String str2 = eVar3.f279391b;
                    if (str2 != null && (bVar2 = (kd4.b) map10.get(str2)) != null) {
                        bVar2.b();
                    }
                    bVar16.f(str);
                    boolean z38 = x8.f182599a;
                    bVar16.d(System.currentTimeMillis() - j39);
                    bVar16.g(String.valueOf(i17));
                    map10.put(str, bVar16);
                    eVar3.f279391b = str;
                    m2.j("MicroMsg.VoIPOpReport", "rotate device " + i17, null);
                    break;
                }
                break;
            case 26:
                v.aa().getClass();
                j jVar5 = id4.c.f269444d;
                if (jVar5 != null) {
                    m2.j("MicroMsg.VoIPRenderReport", "onDecodeModeChanged toSoft:true", null);
                    long j46 = v.aa().f269437q;
                    HashMap map11 = jVar5.f279418b;
                    kd4.b bVar17 = (kd4.b) map11.get("DecodeChangeHard");
                    if (bVar17 != null) {
                        bVar17.b();
                    }
                    kd4.b bVar18 = (kd4.b) map11.get("DecodeChangeSoft");
                    if (bVar18 == null) {
                        bVar18 = new kd4.b();
                    }
                    boolean z39 = x8.f182599a;
                    bVar18.d(System.currentTimeMillis() - j46);
                    bVar18.f288537a = "DecodeChangeSoft";
                    map11.put("DecodeChangeSoft", bVar18);
                    break;
                }
                break;
            case 27:
                Size size = v.aa().f269435o;
                if (size != null && (jVar = id4.c.f269444d) != null) {
                    jVar.l(size, true);
                    break;
                }
                break;
            case 28:
                Size size2 = v.aa().f269435o;
                if (size2 != null && (jVar2 = id4.c.f269444d) != null) {
                    jVar2.k(size2, true);
                    break;
                }
                break;
            case 29:
                int i18 = v.aa().f269423c;
                j jVar6 = id4.c.f269444d;
                if (jVar6 != null) {
                    m2.j("MicroMsg.VoIPRenderReport", "isLocal : trueonRenderRotateChanged " + i18, null);
                    long j47 = v.aa().f269437q;
                    String str3 = "DrawLocalRotateChange" + i18;
                    String str4 = jVar6.f279424h;
                    HashMap map12 = jVar6.f279418b;
                    kd4.b bVar19 = (kd4.b) map12.get(str3);
                    if (bVar19 == null) {
                        bVar19 = new kd4.b();
                    }
                    kd4.b bVar20 = (kd4.b) map12.get(str4);
                    if (bVar20 != null) {
                        bVar20.b();
                        map12.put(str3, bVar20);
                    }
                    boolean z46 = x8.f182599a;
                    bVar19.d(System.currentTimeMillis() - j47);
                    bVar19.f(str3);
                    bVar19.g(String.valueOf(i18));
                    map12.put(str3, bVar19);
                    jVar6.f279429m.add(Integer.valueOf(i18));
                    jVar6.f279424h = str3;
                    break;
                }
                break;
            case 30:
                Size size3 = v.aa().f269436p;
                if (size3 != null && (jVar3 = id4.c.f269444d) != null) {
                    jVar3.l(size3, false);
                    break;
                }
                break;
            case 31:
                Size size4 = v.aa().f269436p;
                if (size4 != null && (jVar4 = id4.c.f269444d) != null) {
                    jVar4.k(size4, false);
                    break;
                }
                break;
        }
    }
}
