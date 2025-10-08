package lk0;

import bv4.n0;
import com.tencent.mm.magicbrush.plugin.scl.reporter.MagicSclBrandReporter$PreloadScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$ActionType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$EventType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$RoleType;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizHostApi;
import com.tencent.pigeon.flutter_magic_brush.MagicSclRequest;
import com.tencent.zidl2.ZidlBrushApiManagerCaller;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import j23.e0;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p23.r0;
import pk0.f0;
import pk0.j0;
import pk0.k0;
import pk0.l0;
import pk0.m0;

@cv4.b
/* loaded from: classes8.dex */
public final class c0 extends bv4.w implements MagicSclRequest, MagicSclBizHostApi, FlutterPlugin, i {

    /* renamed from: f, reason: collision with root package name */
    public static boolean f298539f;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f298540d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f298541e = new HashMap();

    public c0() {
        if (!f298539f) {
            eo.d0.n("magic_brush_zidl");
            f298539f = true;
        }
        mk0.b bVar = new mk0.b(this);
        m2.j("MagicSclFlutterPlugin", "setPropMagicSclRequest in java", null);
        ZidlBrushApiManagerCaller.getInstance().setPropMagicSclRequest(bVar);
    }

    public final j aa(String str) {
        j jVar;
        String str2 = (String) this.f298541e.get(str);
        if (str2 == null || (jVar = (j) this.f298540d.get(str2)) == null) {
            return null;
        }
        if (((a0) jVar).n() != null) {
            return jVar;
        }
        m2.s("MagicSclFlutterPlugin", "invalid provider for " + str + ' ' + str2, null);
        return null;
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void attachFrameSet(String rootId, String frameSetId, String extra) {
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        kotlin.jvm.internal.o.g(extra, "extra");
        j jVarAa = aa(rootId);
        if (jVarAa != null) {
            jVarAa.attachFrameSet(rootId, frameSetId, extra);
        }
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void changeFrameSetData(String rootId, String data, String extInfo) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        j jVarAa = aa(rootId);
        if (jVarAa == null || (f0Var = (f0) ((a0) jVarAa).f298528e.get(rootId)) == null) {
            return;
        }
        f0Var.a(data, extInfo);
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void clickFrameSet(String rootId, String frameSetId, String magicbrushViewId) throws JSONException {
        j0 j0VarN;
        nk0.x xVarN;
        f0 f0Var;
        Object next;
        oh5.f0 f0Var2;
        String str;
        String str2;
        Object str3;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        kotlin.jvm.internal.o.g(magicbrushViewId, "magicbrushViewId");
        j jVarAa = aa(rootId);
        if (jVarAa == null || (j0VarN = ((a0) jVarAa).n()) == null || (xVarN = j0VarN.N(frameSetId)) == null || (f0Var = xVarN.f312496c) == null) {
            return;
        }
        j0 j0Var = f0Var.f327880i;
        l0 l0Var = j0Var.f327890m;
        l0Var.getClass();
        Collection collectionValues = l0Var.f327920a.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((k0) next).b(), magicbrushViewId)) {
                    break;
                }
            }
        }
        k0 k0Var = (k0) next;
        if (k0Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() + new Random().nextInt(1000);
            m0 m0Var = j0Var.f327886f;
            m0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", f0Var.f327872a);
            jSONObject.put("frameSetRootId", f0Var.f327876e);
            int i16 = 63;
            String string = "0";
            if (jCurrentTimeMillis != 0) {
                if (jCurrentTimeMillis == 0) {
                    str3 = "0";
                } else if (jCurrentTimeMillis > 0) {
                    str3 = Long.toString(jCurrentTimeMillis, 10);
                } else {
                    char[] cArr = new char[64];
                    long j16 = (jCurrentTimeMillis >>> 1) / 5;
                    long j17 = 10;
                    cArr[63] = Character.forDigit((int) (jCurrentTimeMillis - (j16 * j17)), 10);
                    int i17 = 63;
                    while (j16 > 0) {
                        i17--;
                        cArr[i17] = Character.forDigit((int) (j16 % j17), 10);
                        j16 /= j17;
                    }
                    str3 = new String(cArr, i17, 64 - i17);
                }
                jSONObject.put("clickId", str3);
            }
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("frameSetId", xVarN.f312495b);
            jSONObject2.put("viewId", xVarN.f312509p);
            jSONObject2.put("frameSetName", xVarN.f312494a);
            jSONObject2.put("canvasId", k0Var.f327904a);
            jSONArray.put(jSONObject2);
            jSONObject.put("frameSets", jSONArray);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            m0Var.a("surface:frameSet:click", string2);
            y33.i iVar = (y33.i) n0.c(y33.i.class);
            e0 e0Var = j0Var.f327887g;
            if (e0Var == null || (str = ((r0) e0Var).f323881b) == null) {
                str = "";
            }
            String strO0 = wk5.n0.o0(str, "-", str);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            IMagicBrushClickEnumExt$RoleType iMagicBrushClickEnumExt$RoleType = IMagicBrushClickEnumExt$RoleType.ADClient;
            if (jCurrentTimeMillis == 0) {
                str2 = string;
                IMagicBrushClickEnumExt$EventType iMagicBrushClickEnumExt$EventType = IMagicBrushClickEnumExt$EventType.FrontEndClick;
                IMagicBrushClickEnumExt$ActionType iMagicBrushClickEnumExt$ActionType = IMagicBrushClickEnumExt$ActionType.NativeTriggerClick;
                String str4 = xVarN.f312494a;
                kotlin.jvm.internal.o.d(iVar);
                y33.i.L7(iVar, strO0, 0, jCurrentTimeMillis2, str2, iMagicBrushClickEnumExt$RoleType, iMagicBrushClickEnumExt$EventType, iMagicBrushClickEnumExt$ActionType, 0, 0, null, str4, y61.i.CTRL_INDEX, null);
                f0Var2 = oh5.f0.f319900a;
            } else if (jCurrentTimeMillis > 0) {
                string = Long.toString(jCurrentTimeMillis, 10);
                str2 = string;
                IMagicBrushClickEnumExt$EventType iMagicBrushClickEnumExt$EventType2 = IMagicBrushClickEnumExt$EventType.FrontEndClick;
                IMagicBrushClickEnumExt$ActionType iMagicBrushClickEnumExt$ActionType2 = IMagicBrushClickEnumExt$ActionType.NativeTriggerClick;
                String str42 = xVarN.f312494a;
                kotlin.jvm.internal.o.d(iVar);
                y33.i.L7(iVar, strO0, 0, jCurrentTimeMillis2, str2, iMagicBrushClickEnumExt$RoleType, iMagicBrushClickEnumExt$EventType2, iMagicBrushClickEnumExt$ActionType2, 0, 0, null, str42, y61.i.CTRL_INDEX, null);
                f0Var2 = oh5.f0.f319900a;
            } else {
                char[] cArr2 = new char[64];
                long j18 = (jCurrentTimeMillis >>> 1) / 5;
                long j19 = 10;
                cArr2[63] = Character.forDigit((int) (jCurrentTimeMillis - (j18 * j19)), 10);
                while (j18 > 0) {
                    i16--;
                    cArr2[i16] = Character.forDigit((int) (j18 % j19), 10);
                    j18 /= j19;
                }
                str2 = new String(cArr2, i16, 64 - i16);
                IMagicBrushClickEnumExt$EventType iMagicBrushClickEnumExt$EventType22 = IMagicBrushClickEnumExt$EventType.FrontEndClick;
                IMagicBrushClickEnumExt$ActionType iMagicBrushClickEnumExt$ActionType22 = IMagicBrushClickEnumExt$ActionType.NativeTriggerClick;
                String str422 = xVarN.f312494a;
                kotlin.jvm.internal.o.d(iVar);
                y33.i.L7(iVar, strO0, 0, jCurrentTimeMillis2, str2, iMagicBrushClickEnumExt$RoleType, iMagicBrushClickEnumExt$EventType22, iMagicBrushClickEnumExt$ActionType22, 0, 0, null, str422, y61.i.CTRL_INDEX, null);
                f0Var2 = oh5.f0.f319900a;
            }
        } else {
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            m2.s(j0Var.O(), "canvas not found for " + xVarN, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String createFrameSet(java.lang.String r7, java.lang.String r8, long r9) {
        /*
            r6 = this;
            java.lang.String r0 = "rootId"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "MagicSclFlutterPlugin"
            java.lang.String r1 = "receive create request"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            lk0.j r0 = r6.aa(r7)
            if (r0 == 0) goto Lae
            int r1 = (int) r9
            lk0.a0 r0 = (lk0.a0) r0
            java.util.HashMap r3 = r0.f298528e
            java.lang.Object r3 = r3.get(r7)
            pk0.f0 r3 = (pk0.f0) r3
            if (r3 != 0) goto L43
            java.lang.String r0 = "MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "frameSetRoot for "
            r1.<init>(r3)
            r1.append(r7)
            java.lang.String r3 = " not found! create: "
            r1.append(r3)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)
            java.lang.String r0 = ""
            goto Lb0
        L43:
            java.lang.String r3 = "MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "createFrameSet "
            r4.<init>(r5)
            r4.append(r7)
            r5 = 32
            r4.append(r5)
            r4.append(r8)
            r4.append(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            java.util.HashSet r3 = r0.f298533m
            monitor-enter(r3)
            nk0.x r1 = r0.e(r7, r8, r1)     // Catch: java.lang.Throwable -> Lab
            if (r1 == 0) goto L90
            boolean r4 = r1.f312506m     // Catch: java.lang.Throwable -> Lab
            if (r4 != 0) goto L91
            tk0.l0 r4 = tk0.l0.f365117a     // Catch: java.lang.Throwable -> Lab
            java.util.HashMap r5 = r0.f298528e     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r5 = r5.get(r7)     // Catch: java.lang.Throwable -> Lab
            kotlin.jvm.internal.o.d(r5)     // Catch: java.lang.Throwable -> Lab
            pk0.f0 r5 = (pk0.f0) r5     // Catch: java.lang.Throwable -> Lab
            pk0.j0 r5 = r5.f327880i     // Catch: java.lang.Throwable -> Lab
            j23.e0 r5 = r5.f327887g     // Catch: java.lang.Throwable -> Lab
            if (r5 == 0) goto L8a
            p23.r0 r5 = (p23.r0) r5     // Catch: java.lang.Throwable -> Lab
            java.lang.String r5 = r5.f323881b     // Catch: java.lang.Throwable -> Lab
            if (r5 != 0) goto L8c
        L8a:
            java.lang.String r5 = ""
        L8c:
            r4.b(r1, r5)     // Catch: java.lang.Throwable -> Lab
            goto L91
        L90:
            r1 = r2
        L91:
            if (r1 == 0) goto L99
            r0.a(r1)     // Catch: java.lang.Throwable -> Lab
            r1.b()     // Catch: java.lang.Throwable -> Lab
        L99:
            monitor-exit(r3)
            if (r1 == 0) goto La8
            lk0.r r3 = new lk0.r
            r3.<init>(r0, r1)
            zs4.b.g(r3)
            java.lang.String r0 = r1.f312495b
            if (r0 != 0) goto Lb0
        La8:
            java.lang.String r0 = ""
            goto Lb0
        Lab:
            r7 = move-exception
            monitor-exit(r3)
            throw r7
        Lae:
            java.lang.String r0 = ""
        Lb0:
            java.lang.String r1 = "MagicSclFlutterPlugin"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "createFrameSet in root: "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r7 = ", name: "
            r3.append(r7)
            r3.append(r8)
            java.lang.String r7 = ", id: "
            r3.append(r7)
            r3.append(r0)
            java.lang.String r7 = " viewId: "
            r3.append(r7)
            r3.append(r9)
            java.lang.String r7 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: lk0.c0.createFrameSet(java.lang.String, java.lang.String, long):java.lang.String");
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public String createFrameSetRoot(String bizName, String path, String query) {
        oh5.f0 f0Var;
        String str;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        j jVar = (j) this.f298540d.get(bizName);
        String str3 = "";
        if (jVar != null) {
            a0 a0Var = (a0) jVar;
            if (a0Var.n() != null) {
                f0 f0VarB = a0Var.b(path, query);
                if (f0VarB != null) {
                    a0Var.f298528e.put(f0VarB.f327876e, f0VarB);
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.e("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "no frameSet root", null);
                    ((y33.i) n0.c(y33.i.class)).xb("MagicBrandNoFrameSetRoot", 0, null, 1.0f);
                }
                if (f0VarB != null && (str = f0VarB.f327876e) != null) {
                    str3 = str;
                }
                this.f298541e.put(str3, bizName);
                m2.j("MagicSclFlutterPlugin", "createFrameSetRoot " + str3 + ",path:" + path + ",query:" + query, null);
                return str3;
            }
            m2.s("MagicSclFlutterPlugin", "invalid provider for ".concat(bizName), null);
        }
        m2.e("MagicSclFlutterPlugin", "createFrameSetRoot for biz " + bizName + " failed...", null);
        return "";
    }

    public void da(String bizName, j handler) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f298540d.put(bizName, handler);
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void destroyFrameSet(String rootId, String frameSetId) {
        j0 j0VarN;
        nk0.x xVarN;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        j jVarAa = aa(rootId);
        if (jVarAa != null && (j0VarN = ((a0) jVarAa).n()) != null && (xVarN = j0VarN.N(frameSetId)) != null) {
            xVarN.i();
        }
        m2.j("MagicSclFlutterPlugin", "destroyFrameSet in root: " + rootId + ", id: " + frameSetId, null);
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void destroyFrameSetRoot(String rootId) {
        j jVar;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        m2.j("MagicSclFlutterPlugin", "destroyFrameSetRoot, in root: ".concat(rootId), null);
        String str = (String) this.f298541e.remove(rootId);
        if (str == null || (jVar = (j) this.f298540d.get(str)) == null) {
            return;
        }
        ((a0) jVar).c(rootId);
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void detachFrameSet(String rootId, String frameSetId) {
        j0 j0VarN;
        nk0.x xVarN;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        j jVarAa = aa(rootId);
        if (jVarAa == null || (j0VarN = ((a0) jVarAa).n()) == null || (xVarN = j0VarN.N(frameSetId)) == null) {
            return;
        }
        xVarN.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getFrameSetCoverPath(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "rootId"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "frameSetId"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            java.util.HashMap r0 = r9.f298541e
            java.lang.Object r10 = r0.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r0 = ""
            if (r10 != 0) goto L1a
            r5 = r0
            goto L1b
        L1a:
            r5 = r10
        L1b:
            java.lang.Class<wk0.i> r10 = wk0.i.class
            bv4.m r1 = bv4.n0.c(r10)
            wk0.i r1 = (wk0.i) r1
            wk0.m r1 = (wk0.m) r1
            boolean r1 = r1.fa(r5)
            if (r1 != 0) goto L2c
            return r0
        L2c:
            bv4.m r1 = bv4.n0.c(r10)
            wk0.i r1 = (wk0.i) r1
            wk0.m r1 = (wk0.m) r1
            boolean r1 = r1.da(r5, r11)
            if (r1 != 0) goto L88
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            bv4.m r10 = bv4.n0.c(r10)
            wk0.i r10 = (wk0.i) r10
            wk0.m r10 = (wk0.m) r10
            java.lang.String r10 = r10.aa(r5, r11)
            com.tencent.mm.vfs.z7 r10 = com.tencent.mm.vfs.z7.a(r10)
            r1.<init>(r10)
            com.tencent.mm.vfs.r6 r10 = r1.r()
            r1 = 0
            if (r10 == 0) goto L67
            java.lang.String[] r10 = r10.B()
            if (r10 == 0) goto L67
            int r10 = r10.length
            r2 = 1
            if (r10 != 0) goto L62
            r10 = r2
            goto L63
        L62:
            r10 = r1
        L63:
            r10 = r10 ^ r2
            if (r10 != r2) goto L67
            goto L68
        L67:
            r2 = r1
        L68:
            if (r2 == 0) goto L87
            java.lang.Class<tk0.s> r10 = tk0.s.class
            bv4.m r10 = bv4.n0.c(r10)
            tk0.s r10 = (tk0.s) r10
            java.lang.String r2 = "tryShowCover"
            java.lang.String r3 = "noCorrectCover"
            java.lang.String r4 = ""
            java.lang.String r6 = ""
            java.lang.String r7 = bl0.a.b(r11)
            java.lang.String[] r8 = new java.lang.String[r1]
            r1 = r10
            tk0.d0 r1 = (tk0.d0) r1
            r1.aa(r2, r3, r4, r5, r6, r7, r8)
        L87:
            return r0
        L88:
            bv4.m r10 = bv4.n0.c(r10)
            wk0.i r10 = (wk0.i) r10
            wk0.m r10 = (wk0.m) r10
            java.lang.String r10 = r10.aa(r5, r11)
            java.lang.String r11 = "getFrameSetCoverPath: "
            java.lang.String r11 = r11.concat(r10)
            r0 = 0
            java.lang.String r1 = "MagicSclFlutterPlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: lk0.c0.getFrameSetCoverPath(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclBizHostApi
    public void invoke(String bizName, String apiName, byte[] bArr, di5.l callback) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(apiName, "apiName");
        kotlin.jvm.internal.o.g(callback, "callback");
        j jVar = (j) this.f298540d.get(bizName);
        if (jVar != null) {
            ki5.g gVar = (ki5.g) ((a0) jVar).d().get(apiName);
            if (gVar != null) {
                ((di5.q) gVar).invoke(apiName, bArr, new w(callback));
            } else {
                Result.Companion companion = Result.INSTANCE;
                callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new oh5.k(apiName.concat(" is not implemented in host"))))));
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Result.Companion companion2 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new IllegalAccessException("BizName " + bizName + " not found")))));
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MagicSclRequest.Companion companion = MagicSclRequest.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MagicSclRequest.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        MagicSclBizHostApi.Companion companion2 = MagicSclBizHostApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        MagicSclBizHostApi.Companion.setUp$default(companion2, binaryMessenger2, this, null, 4, null);
        m2.j("MagicSclFlutterPlugin", "onAttachedToEngine", null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MagicSclRequest.Companion companion = MagicSclRequest.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MagicSclRequest.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        MagicSclBizHostApi.Companion companion2 = MagicSclBizHostApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        MagicSclBizHostApi.Companion.setUp$default(companion2, binaryMessenger2, null, null, 4, null);
        m2.j("MagicSclFlutterPlugin", "onDetachedFromEngine", null);
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void pauseFrameSetRoot(String rootId) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        j jVarAa = aa(rootId);
        if (jVarAa == null || (f0Var = (f0) ((a0) jVarAa).f298528e.get(rootId)) == null) {
            return;
        }
        f0Var.e();
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void preInitFrameSet(String rootId, String name, String data, String extInfo, di5.l callback) throws Throwable {
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        oh5.f0 f0Var = null;
        m2.j("MagicSclFlutterPlugin", "preLayout from flutter " + rootId + " frameSet:" + name + " data:" + data.length() + " ext:" + extInfo, null);
        WeakReference weakReference = new WeakReference(callback);
        j jVarAa = aa(rootId);
        if (jVarAa != null) {
            ((a0) jVarAa).f(rootId, name, data, MagicSclBrandReporter$PreloadScene.InBox, extInfo, new b0(weakReference));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Double.valueOf(0.0d))));
        }
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void redrawFrameSet(String rootId, String frameSetId) throws JSONException {
        f0 f0Var;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        j jVarAa = aa(rootId);
        if (jVarAa != null) {
            a0 a0Var = (a0) jVarAa;
            nk0.x xVarDa = ((nk0.z) ((ok0.r) n0.c(ok0.r.class))).da(frameSetId);
            if (xVarDa == null || (f0Var = (f0) a0Var.f298528e.get(rootId)) == null) {
                return;
            }
            f0Var.g(xVarDa);
        }
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void redrawFrameSetRoot(String rootId) throws JSONException {
        f0 f0Var;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        j jVarAa = aa(rootId);
        if (jVarAa == null || (f0Var = (f0) ((a0) jVarAa).f298528e.get(rootId)) == null) {
            return;
        }
        f0Var.f();
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void resizeFrameSet(String rootId, String frameSetId, double d16, double d17) {
        nk0.x xVarN;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        j jVarAa = aa(rootId);
        if (jVarAa != null) {
            int iA = fi5.d.a(d16);
            int iA2 = fi5.d.a(d17);
            m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "resizeFrameSet " + rootId + ' ' + frameSetId + ' ' + iA + ' ' + iA2, null);
            j0 j0VarN = ((a0) jVarAa).n();
            if (j0VarN == null || (xVarN = j0VarN.N(frameSetId)) == null) {
                return;
            }
            xVarN.j(iA, iA2);
        }
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void resumeFrameSetRoot(String rootId) throws JSONException {
        f0 f0Var;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        j jVarAa = aa(rootId);
        if (jVarAa == null || (f0Var = (f0) ((a0) jVarAa).f298528e.get(rootId)) == null) {
            return;
        }
        f0Var.i();
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicSclRequest
    public void scrollFrameSet(String rootId, String frameSetId, double d16, double d17) throws JSONException {
        j0 j0VarN;
        nk0.x xVarN;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        j jVarAa = aa(rootId);
        if (jVarAa == null || (j0VarN = ((a0) jVarAa).n()) == null || (xVarN = j0VarN.N(frameSetId)) == null) {
            return;
        }
        xVarN.g(d16, d17);
    }
}
