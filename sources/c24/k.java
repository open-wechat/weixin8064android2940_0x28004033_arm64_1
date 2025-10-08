package c24;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import wq4.l26;
import wq4.o16;
import wq4.r95;
import wq4.x16;

/* loaded from: classes4.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public final ArrayList a(String username, boolean z16) {
        List<e24.j> listD1;
        kotlin.jvm.internal.o.g(username, "username");
        ArrayList arrayList = new ArrayList();
        if (z16) {
            v14.v vVar = v14.w.f377876t;
            e24.l lVarI = vVar.i();
            boolean zD0 = x8.D0(vVar.e(), username);
            int iE = kc.e();
            v14.n.f377868a.a();
            listD1 = lVarI.e1(username, zD0, iE - 86400);
        } else {
            v14.v vVar2 = v14.w.f377876t;
            e24.l lVarI2 = vVar2.i();
            boolean zD02 = x8.D0(vVar2.e(), username);
            int iE2 = kc.e();
            v14.n.f377868a.a();
            listD1 = lVarI2.d1(username, zD02, iE2 - 86400, true);
        }
        for (e24.j jVar : listD1) {
            l26 l26VarG0 = jVar.G0();
            o16 o16Var = l26VarG0.f403696h;
            if (o16Var != null && o16Var.f406187e.size() != 0) {
                z14.g storyItemScene = (2 & 2) != 0 ? z14.g.f441072d : null;
                kotlin.jvm.internal.o.g(storyItemScene, "storyItemScene");
                arrayList.add(new z14.f(jVar, jVar.G0(), storyItemScene));
                m2.j("MicroMsg.Gallery.GalleryController", "getGalleryItemsFromDb story username " + username + ' ' + arrayList.size() + " content " + ((x16) l26VarG0.f403696h.f406187e.get(0)).f413921h + " and " + ((x16) l26VarG0.f403696h.f406187e.get(0)).f413919f + " id:" + jVar.field_storyID + " storyUsername: " + jVar.field_userName + " tryCount:" + jVar.E0().f414840e + " flag:" + jVar.field_localFlag, null);
            }
        }
        return arrayList;
    }

    public final ArrayList b(String username, String date) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(date, "date");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) v14.w.f377876t.i().m1(username, (int) (new SimpleDateFormat("yyyy-MM-dd").parse(date).getTime() / 1000))).iterator();
        while (it.hasNext()) {
            e24.j jVar = (e24.j) it.next();
            l26 l26VarG0 = jVar.G0();
            o16 o16Var = l26VarG0.f403696h;
            if (o16Var != null && o16Var.f406187e.size() != 0) {
                arrayList.add(new z14.f(jVar, jVar.G0(), z14.g.f441072d));
                m2.j("MicroMsg.Gallery.GalleryController", "getGalleryItemsFromDbByDate story username " + username + ' ' + arrayList.size() + " content " + ((x16) l26VarG0.f403696h.f406187e.get(0)).f413921h + " and " + ((x16) l26VarG0.f403696h.f406187e.get(0)).f413919f + " id:" + jVar.field_storyID + " storyUsername: " + jVar.field_userName, null);
            }
        }
        return arrayList;
    }

    public final z14.f c(String username, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        m2.j("MicroMsg.Gallery.GalleryController", "LogStory: loadSyncData ".concat(username), null);
        v14.v vVar = v14.w.f377876t;
        e24.f fVarX0 = vVar.g().x0(username);
        if (fVarX0.field_syncId == 0) {
            return null;
        }
        if (z16) {
            e24.j jVarS0 = vVar.i().S0(fVarX0.field_syncId);
            e24.j jVar = new e24.j();
            jVar.field_storyID = fVarX0.field_syncId;
            jVar.field_createTime = fVarX0.field_storyPostTime;
            jVar.field_userName = fVarX0.getUserName();
            l26 l26Var = new l26();
            o16 o16Var = new o16();
            r95 r95Var = new r95();
            r95Var.f408896e = 0.0f;
            r95Var.f408895d = 0.0f;
            l26Var.f403695g = r95Var;
            l26Var.f403696h = o16Var;
            l26Var.f403692d = "";
            l26Var.f403694f = 0;
            l26Var.f403693e = fVarX0.getUserName();
            l26Var.f403694f = fVarX0.field_storyPostTime;
            x16 x16Var = new x16();
            x16Var.f413917d = "empty_" + kc.c();
            if (jVarS0 != null && jVarS0.G0().f403699n == 0) {
                String str = fVarX0.field_newThumbUrl;
                if (str == null) {
                    str = "";
                }
                x16Var.f413921h = str;
                String str2 = fVarX0.field_newVideoUrl;
                x16Var.f413919f = str2 != null ? str2 : "";
            }
            l26Var.f403696h.f406187e.add(x16Var);
            jVar.K0(l26Var);
            return new z14.f(jVar, l26Var, null, 4, null);
        }
        e24.j jVar2 = new e24.j();
        jVar2.field_storyID = fVarX0.field_syncId;
        jVar2.field_createTime = fVarX0.field_storyPostTime;
        jVar2.field_userName = fVarX0.getUserName();
        l26 l26Var2 = new l26();
        o16 o16Var2 = new o16();
        r95 r95Var2 = new r95();
        r95Var2.f408896e = 0.0f;
        r95Var2.f408895d = 0.0f;
        l26Var2.f403695g = r95Var2;
        l26Var2.f403696h = o16Var2;
        l26Var2.f403692d = "";
        l26Var2.f403694f = 0;
        l26Var2.f403693e = fVarX0.getUserName();
        l26Var2.f403694f = fVarX0.field_storyPostTime;
        x16 x16Var2 = new x16();
        x16Var2.f413917d = "empty_" + kc.c();
        String str3 = fVarX0.field_newThumbUrl;
        if (str3 == null) {
            str3 = "";
        }
        x16Var2.f413921h = str3;
        String str4 = fVarX0.field_newVideoUrl;
        x16Var2.f413919f = str4 != null ? str4 : "";
        long j16 = fVarX0.field_duration;
        x16Var2.f413936z = j16 > 0 ? (float) (j16 / 1000.0d) : 0.0f;
        l26Var2.f403696h.f406187e.add(x16Var2);
        jVar2.K0(l26Var2);
        return new z14.f(jVar2, l26Var2, null, 4, null);
    }
}
