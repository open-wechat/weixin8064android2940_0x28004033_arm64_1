package v14;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tavkit.component.TAVExporter;
import e80.e1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import nt0.s1;
import rg0.j1;
import tw4.u7;
import wq4.l26;

/* loaded from: classes4.dex */
public final class l implements so4.a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // so4.a
    public boolean a(Context context, String[] args, String username) throws IOException {
        boolean z16;
        boolean z17;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences.Editor editorPutInt2;
        SharedPreferences.Editor editorPutInt3;
        SharedPreferences.Editor editorPutInt4;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutInt5;
        SharedPreferences.Editor editorPutInt6;
        SharedPreferences.Editor editorPutInt7;
        SharedPreferences.Editor editorPutInt8;
        kotlin.jvm.internal.o.g(args, "args");
        kotlin.jvm.internal.o.g(username, "username");
        m2.j("MicroMsg.StoryCommand", ph5.z.Y(args, null, null, null, 0, null, null, 63, null), null);
        if (args.length <= 1) {
            return false;
        }
        String str = args[1];
        int iHashCode = str.hashCode();
        c0 c0Var = c0.f377846a;
        String string = "";
        switch (iHashCode) {
            case -2127268982:
                z16 = false;
                z17 = true;
                if (str.equals("strangerDump")) {
                    Iterator it = ((ArrayList) w.f377876t.g().G0()).iterator();
                    while (it.hasNext()) {
                        e24.f fVar = (e24.f) it.next();
                        m2.j("MicroMsg.StoryCommand", "strangerDump " + fVar.getUserName() + ' ' + fVar.field_syncId + ' ' + fVar.field_readId + ' ' + fVar.field_storyPostTime + ' ' + fVar.field_updateTime, null);
                    }
                    return z17;
                }
                return z16;
            case -2126867668:
                z16 = false;
                z17 = true;
                if (str.equals("strangerRead")) {
                    Iterator it5 = ((ArrayList) w.f377876t.g().G0()).iterator();
                    while (it5.hasNext()) {
                        e24.f fVar2 = (e24.f) it5.next();
                        fVar2.field_readId = fVar2.field_syncId;
                        w.f377876t.g().g1(fVar2);
                    }
                    return z17;
                }
                return z16;
            case -2122675824:
                z16 = false;
                z17 = true;
                if (str.equals("dumpFile")) {
                    c0Var.c();
                    return z17;
                }
                return z16;
            case -2113815067:
                z16 = false;
                if (str.equals("testcopyDb")) {
                    String str2 = j1.u().h() + "StoryMicroMsg.db";
                    String strConcat = w.f377876t.b().concat("StoryMicroMsg.db");
                    w6.c(str2, strConcat);
                    m2.j("MicroMsg.StoryCommand", "copydb " + strConcat, null);
                    z17 = true;
                    u7.makeText(a3.f181960a, "copydb done", 1).show();
                    return z17;
                }
                return z16;
            case -1699823967:
                z16 = false;
                if (str.equals("resetFirst")) {
                    j1.u().d().x(y2.USERINFO_STORY_BUBBLE_COUNT_INT, 0);
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.USERINFO_STORY_GALLERY_FIRST_BOOLEAN_SYNC;
                    Boolean bool = Boolean.FALSE;
                    r2VarD.x(y2Var, bool);
                    j1.u().d().x(y2.USERINFO_STORY_CAPTURE_FIRST_BOOLEAN_SYNC, bool);
                    z17 = true;
                    return z17;
                }
                return z16;
            case -1522028681:
                if (str.equals("strangerClear")) {
                    Iterator it6 = ((ArrayList) w.f377876t.g().O0()).iterator();
                    while (it6.hasNext()) {
                        w.f377876t.g().delete((e24.f) it6.next(), new String[0]);
                    }
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case -1408241804:
                if (str.equals("testDumpInfo")) {
                    v vVar = w.f377876t;
                    Cursor cursorJ = vVar.k().f218073d.j("select count(*) from StoryVideoCacheInfo", null);
                    int count = cursorJ.getCount();
                    cursorJ.close();
                    String str3 = "StoryVideoCacheInfo resultData " + count;
                    Cursor cursorJ2 = vVar.i().f218065h.j("select count(*) from MMStoryInfo", null);
                    int count2 = cursorJ2.getCount();
                    cursorJ2.close();
                    m2.j("MicroMsg.StoryCommand", "info1 " + str3 + " info2 " + ("MMStoryInfo resultData " + count2), null);
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case -534114059:
                if (str.equals("allmockData")) {
                    String str4 = args[2];
                    v vVar2 = w.f377876t;
                    e24.f fVarX0 = vVar2.g().x0("foreverzeus");
                    e24.l lVarI = vVar2.i();
                    boolean zD0 = x8.D0(vVar2.e(), "foreverzeus");
                    int iE = kc.e();
                    n.f377868a.a();
                    e24.k kVar = e24.l.f218051m;
                    List listD1 = lVarI.d1("foreverzeus", zD0, iE - 86400, false);
                    if (listD1.isEmpty()) {
                        u7.makeText(a3.f181960a, "allmockData error1", 1).show();
                    } else {
                        ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
                        List<String> listM = s1.m(str4);
                        if (listM != null) {
                            for (String str5 : listM) {
                                v vVar3 = w.f377876t;
                                e24.g gVarG = vVar3.g();
                                kotlin.jvm.internal.o.d(str5);
                                e24.f fVarX02 = gVarG.x0(str5);
                                int i16 = (int) fVarX02.systemRowid;
                                if (!fVarX02.isValid()) {
                                    fVarX0.field_userName = str5;
                                    fVarX0.field_storyPostTime = (int) SystemClock.elapsedRealtime();
                                    fVarX0.systemRowid = -1L;
                                    if (i16 < 0) {
                                        vVar3.g().insert(fVarX0);
                                    } else {
                                        vVar3.g().m1(i16 * 1, fVarX0);
                                    }
                                }
                                e24.j jVar = (e24.j) listD1.get(0);
                                jVar.field_userName = str5;
                                jVar.field_createTime = kc.e();
                                l26 l26VarG0 = jVar.G0();
                                l26VarG0.f403693e = str5;
                                jVar.O0(l26VarG0);
                                vVar3.i().insert(jVar);
                            }
                        }
                        u7.makeText(a3.f181960a, "allmockData done", 1).show();
                    }
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case -505421199:
                if (str.equals("copyfile")) {
                    String path = args[2];
                    c0Var.c();
                    kotlin.jvm.internal.o.g(path, "path");
                    v vVar4 = w.f377876t;
                    c0Var.b(vVar4.b().concat("cpfiles/"), true);
                    z7 z7VarA = z7.a(path);
                    String str6 = z7VarA.f199965f;
                    if (str6 != null) {
                        String strK = e8.k(str6, false, false);
                        if (!str6.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                    if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(vVar4.b());
                        sb6.append("cpfiles/");
                        String strSubstring = z7VarA.f199965f;
                        int iLastIndexOf = strSubstring.lastIndexOf("/");
                        if (iLastIndexOf >= 0) {
                            strSubstring = strSubstring.substring(iLastIndexOf + 1);
                        }
                        sb6.append(strSubstring);
                        string = sb6.toString();
                        m2.j("MicroMsg.StoryFileNameUtil", "copy file path " + path + " newPath " + string, null);
                        w6.c(path, string);
                    }
                    u7.makeText(a3.f181960a, "copyFile done " + string, 1).show();
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case -350339842:
                if (str.equals("reseti2v")) {
                    sharedPreferences = context != null ? context.getSharedPreferences("storyi2v", 0) : null;
                    if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutInt = editorEdit.putInt("storyi2v_bitRate", 3500000)) != null && (editorPutInt2 = editorPutInt.putInt("storyi2v_frameRate", 15)) != null && (editorPutInt3 = editorPutInt2.putInt("storyi2v_iFrameInterval", 10)) != null && (editorPutInt4 = editorPutInt3.putInt("storyi2v_MaxSize", TAVExporter.VIDEO_EXPORT_WIDTH)) != null) {
                        editorPutInt4.commit();
                    }
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 102573:
                if (str.equals("i2v")) {
                    int iD1 = x8.D1(args[2], 0);
                    int iD12 = x8.D1(args[3], 0);
                    int iD13 = x8.D1(args[4], 0);
                    int iD14 = x8.D1(args[5], 0);
                    sharedPreferences = context != null ? context.getSharedPreferences("storyi2v", 0) : null;
                    if (sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null && (editorPutInt5 = editorEdit2.putInt("storyi2v_bitRate", iD1)) != null && (editorPutInt6 = editorPutInt5.putInt("storyi2v_frameRate", iD12)) != null && (editorPutInt7 = editorPutInt6.putInt("storyi2v_iFrameInterval", iD13)) != null && (editorPutInt8 = editorPutInt7.putInt("storyi2v_MaxSize", iD14)) != null) {
                        editorPutInt8.commit();
                    }
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 149228377:
                if (str.equals("allmakeData")) {
                    int iD15 = x8.D1(args[2], 0);
                    m2.j("MicroMsg.StoryCommand", "testMakeData datacount " + iD15, null);
                    v vVar5 = w.f377876t;
                    e24.l lVarI2 = vVar5.i();
                    boolean zD02 = x8.D0(vVar5.e(), "ychengo");
                    int iE2 = kc.e();
                    n.f377868a.a();
                    e24.k kVar2 = e24.l.f218051m;
                    int i17 = 0;
                    List listD12 = lVarI2.d1("ychengo", zD02, iE2 - 86400, false);
                    int i18 = 0;
                    while (i18 < iD15) {
                        e24.j jVar2 = (e24.j) listD12.get(i17);
                        jVar2.field_userName = "ychengo";
                        jVar2.field_createTime = kc.e();
                        l26 l26VarG02 = jVar2.G0();
                        l26VarG02.f403693e = "ychengo";
                        jVar2.O0(l26VarG02);
                        w.f377876t.i().insert(jVar2);
                        i18++;
                        i17 = 0;
                    }
                    u7.makeText(a3.f181960a, "testMakeData done " + iD15, 1).show();
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 536375440:
                if (str.equals("allunread")) {
                    v vVar6 = w.f377876t;
                    vVar6.i().G0();
                    vVar6.k().x0();
                    w6.f(vVar6.a());
                    Iterator it7 = ((ArrayList) vVar6.g().O0()).iterator();
                    while (it7.hasNext()) {
                        e24.f fVar3 = (e24.f) it7.next();
                        fVar3.field_readId = 0L;
                        fVar3.field_md5 = "";
                        fVar3.field_preLoadResource = 0L;
                        fVar3.field_preloadMediaId = "";
                        fVar3.field_preloadStoryId = 0L;
                        w.f377876t.g().m1(fVar3.systemRowid, fVar3);
                    }
                    m2.j("MicroMsg.StoryCommand", "allUnRead done", null);
                    u7.makeText(a3.f181960a, "allUnRead Done", 1).show();
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 769522478:
                if (str.equals("commentClear")) {
                    Iterator it8 = ((ArrayList) w.f377876t.f().x0()).iterator();
                    while (it8.hasNext()) {
                        w.f377876t.f().delete((e24.b) it8.next(), new String[0]);
                    }
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 856773767:
                if (str.equals("cleandb")) {
                    m2.j("MicroMsg.StoryCommand", "cleanDb", null);
                    v vVar7 = w.f377876t;
                    vVar7.k().x0();
                    m2.j("MicroMsg.StoryExtInfoStorage", "dropTable " + vVar7.g().f218045h.delete("StoryExtItem", null, null), null);
                    j1.b().c();
                    if (vVar7.c().f377883h == null) {
                        vVar7.c().f377883h = new e24.n(vVar7.d());
                    }
                    e24.n nVar = vVar7.c().f377883h;
                    kotlin.jvm.internal.o.d(nVar);
                    m2.j("MicroMsg.StoryRoomInfoStorage", "dropTable " + nVar.f218069d.delete("StoryRoomInfo", null, null), null);
                    vVar7.i().G0();
                    w6.f(vVar7.a());
                    m2.j("MicroMsg.VideoEditDataStorage", "dropTable " + ((d80.r2) ((e1) n0.c(e1.class))).da().f423863d.delete(xh3.h.f423862f, null, null), null);
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 1233668806:
                if (str.equals("videoCacheClear")) {
                    e24.p pVarK = w.f377876t.k();
                    ArrayList arrayList = new ArrayList();
                    Cursor cursorJ3 = pVarK.f218073d.j("select * from StoryVideoCacheInfo", null);
                    if (cursorJ3 != null) {
                        while (cursorJ3.moveToNext()) {
                            e24.o oVar = new e24.o();
                            oVar.convertFrom(cursorJ3);
                            arrayList.add(oVar);
                        }
                        cursorJ3.close();
                    }
                    Iterator it9 = arrayList.iterator();
                    while (it9.hasNext()) {
                        w.f377876t.k().delete((e24.o) it9.next(), new String[0]);
                    }
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 1368796312:
                if (str.equals("createFile")) {
                    String strA = w.f377876t.a();
                    m2.j("MicroMsg.StoryFileNameUtil", "dumpCacheDir cache ".concat(strA), null);
                    Iterable iterableT = w6.t(strA, true);
                    for (int i19 = 0; i19 < 100; i19++) {
                        if (iterableT != null) {
                            int i26 = 0;
                            for (Object obj : iterableT) {
                                int i27 = i26 + 1;
                                if (i26 < 0) {
                                    ph5.c0.p();
                                    throw null;
                                }
                                x1 x1Var = (x1) obj;
                                String name = x1Var.f199918b;
                                kotlin.jvm.internal.o.f(name, "name");
                                if (!kotlin.jvm.internal.o.b(".nomedia", name)) {
                                    StringBuilder sb7 = new StringBuilder();
                                    String str7 = x1Var.f199917a;
                                    sb7.append(str7);
                                    sb7.append(System.currentTimeMillis());
                                    w6.c(str7, sb7.toString());
                                    if (i26 <= 2) {
                                    }
                                }
                                i26 = i27;
                            }
                        }
                    }
                    m2.j("MicroMsg.StoryFileNameUtil", "testCreateFiles done cache ".concat(strA), null);
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 1550482439:
                if (str.equals("delfile")) {
                    w6.f(w.f377876t.a());
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            case 2103071987:
                if (str.equals("commentDump")) {
                    Iterator it10 = ((ArrayList) w.f377876t.f().x0()).iterator();
                    while (it10.hasNext()) {
                        e24.b bVar = (e24.b) it10.next();
                        m2.j("MicroMsg.StoryCommand", "commentDump " + bVar.field_storyId + ' ' + bVar.field_readCommentId + ' ' + bVar.field_syncCommentId, null);
                    }
                    z17 = true;
                    return z17;
                }
                z16 = false;
                return z16;
            default:
                z16 = false;
                return z16;
        }
    }
}
