package jz1;

import com.tencent.mm.modelbase.l1;
import tq4.og;
import tq4.pg;

/* loaded from: classes11.dex */
public final class o extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final k f284846a = new k();

    /* renamed from: b, reason: collision with root package name */
    public final l f284847b = new l();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f284846a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f284847b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 12106;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/spam_face_video_upload_rsa";
    }
}
