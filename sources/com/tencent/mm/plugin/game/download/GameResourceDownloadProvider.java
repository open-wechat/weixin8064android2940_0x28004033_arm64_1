package com.tencent.mm.plugin.game.download;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.net.Uri;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import gx.v1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;
import vt2.s1;
import wk5.i0;
import wt2.c;
import wt2.d;
import zu2.a;
import zu2.g;
import zu2.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/game/download/GameResourceDownloadProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GameResourceDownloadProvider extends ContentProvider {

    /* renamed from: e, reason: collision with root package name */
    public static final String f131031e = a3.f181961b + ".plugin.gamecenter.gameResProvider";

    /* renamed from: d, reason: collision with root package name */
    public final UriMatcher f131032d;

    public GameResourceDownloadProvider() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.f131032d = uriMatcher;
        uriMatcher.addURI(f131031e, "res_task", 101);
    }

    public final boolean a(String str) {
        if (str == null || str.length() == 0) {
            m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider,callingPkg isNullOrEmpty ", null);
            return false;
        }
        if (!j1.i().f345523k) {
            m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider,MMKernel uninit", null);
            return false;
        }
        if (j1.b().m()) {
            return true;
        }
        m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider,MMKernel uninit", null);
        return false;
    }

    public final boolean b(r6 r6Var, String str) {
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE == null) {
            return false;
        }
        for (r6 r6Var2 : r6VarArrE) {
            if (r6Var2.x() && o.b(r6Var2.getName(), str)) {
                r6Var2.l();
                return true;
            }
            if (r6Var2.w()) {
                return b(r6Var2, str);
            }
        }
        return false;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Object next;
        o.g(uri, "uri");
        m2.j("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, delete", null);
        String callingPackage = getCallingPackage();
        if (!a(callingPackage)) {
            return 0;
        }
        if (this.f131032d.match(uri) != 101) {
            m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, path not query", null);
            return 0;
        }
        j jVarBa = ((p1) ((s1) n0.c(s1.class))).Ba();
        o.d(callingPackage);
        a aVarG0 = jVarBa.G0(callingPackage);
        if (aVarG0 == null) {
            m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, delete gameResourceDownloadInfo is null", null);
            return 0;
        }
        if (o.b(uri.getQueryParameter("finished"), "true")) {
            d dVar = new d();
            try {
                dVar.parseFrom(aVarG0.field_downloadItemList);
                LinkedList<c> linkedList = dVar.f417179d;
                if (linkedList != null) {
                    for (c cVar : linkedList) {
                        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                        m2.j("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, delete downloadId:" + cVar.f417170d + " ret:" + r0.i().t(cVar.f417170d), null);
                    }
                }
                m2.j("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, delete packageName:" + callingPackage + ", delDownloadInfo: " + ((p1) ((s1) n0.c(s1.class))).Ba().x0(callingPackage), null);
            } catch (Exception unused) {
                m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, delete GameResDownloadList parseFrom error", null);
                w6.f(g.f447568a.d(callingPackage));
                ((p1) ((s1) n0.c(s1.class))).Ba().x0(callingPackage);
            }
            return 0;
        }
        List<String> queryParameters = uri.getQueryParameters("file");
        if (!(queryParameters == null || queryParameters.isEmpty())) {
            d dVar2 = new d();
            try {
                dVar2.parseFrom(aVarG0.field_downloadItemList);
                o.d(queryParameters);
                for (String str2 : queryParameters) {
                    LinkedList linkedList2 = dVar2.f417179d;
                    if (linkedList2 != null) {
                        Iterator it = linkedList2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            String CustomPath = ((c) next).f417178o;
                            o.f(CustomPath, "CustomPath");
                            o.d(str2);
                            if (i0.l(CustomPath, str2, false)) {
                                break;
                            }
                        }
                        c cVar2 = (c) next;
                        if (cVar2 != null) {
                            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                            m2.j("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, delete downloadId:" + cVar2.f417170d + " ret:" + r0.i().t(cVar2.f417170d) + "  fileName = " + cVar2.f417178o, null);
                        }
                    }
                }
            } catch (Exception unused2) {
                String strD = g.f447568a.d(callingPackage);
                o.d(queryParameters);
                for (String str3 : queryParameters) {
                    r6 r6Var = new r6(strD);
                    o.d(str3);
                    m2.j("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, delete success:" + b(r6Var, str3) + "  fileName = " + str3, null);
                }
            }
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri p06) {
        o.g(p06, "p0");
        m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, not support getType", null);
        return "not support getType";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        o.g(uri, "uri");
        m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, not support insert", null);
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018c  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.database.Cursor query(android.net.Uri r18, java.lang.String[] r19, java.lang.String r20, java.lang.String[] r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.download.GameResourceDownloadProvider.query(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String):android.database.Cursor");
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        o.g(uri, "uri");
        m2.e("GameResourceDownloadProvider", "gamelog.gameRes , contentProvider, not support update", null);
        return 0;
    }
}
