package tx4;

import com.tencent.mm.protobuf.j;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import qn4.c;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e */
    public final int f368038e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, c.class, null), j.e(0, AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "", 1, false, null), j.e(0, "sessionId", "", 1, false, null)});
        this.f368038e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, "", ""});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public String getFilePath() {
        return super.getString(this.f368038e + 1);
    }

    public String getSessionId() {
        return super.getString(this.f368038e + 2);
    }

    public c k() {
        return (c) super.getCustom(this.f368038e + 0);
    }

    public void m(c cVar) {
        super.set(this.f368038e + 0, cVar);
    }

    public void o(String str) {
        super.set(this.f368038e + 1, str);
    }

    public void p(String str) {
        super.set(this.f368038e + 2, str);
    }
}
