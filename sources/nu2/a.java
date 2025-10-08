package nu2;

import android.webkit.URLUtil;
import bv4.n0;
import dm.l;
import kotlin.jvm.internal.h0;
import xv.z;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f314744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f314745e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f314746f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f314747g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f314748h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f314749i;

    public a(h0 h0Var, boolean z16, String str, String str2, String str3, b bVar) {
        this.f314744d = h0Var;
        this.f314745e = z16;
        this.f314746f = str;
        this.f314747g = str2;
        this.f314748h = str3;
        this.f314749i = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = (String) this.f314744d.f292782d;
        l lVar = new l();
        lVar.f214947d = "task_GameChatRoomMediaUploader";
        lVar.field_mediaId = str;
        lVar.f214949f = this.f314749i;
        lVar.field_fullpath = this.f314747g;
        lVar.field_needStorage = false;
        lVar.field_priority = 3;
        String str2 = this.f314746f;
        if (URLUtil.isHttpUrl(str2) || URLUtil.isHttpsUrl(str2)) {
            lVar.field_fileType = 2;
            lVar.f214975z = str2;
            lVar.field_authKey = "";
        } else {
            lVar.field_fileId = str2;
            lVar.field_aesKey = this.f314748h;
            if (this.f314745e) {
                lVar.field_fileType = 3;
            } else {
                lVar.field_fileType = 2;
            }
        }
        ((wv.l) ((z) n0.c(z.class))).aa(lVar);
    }
}
