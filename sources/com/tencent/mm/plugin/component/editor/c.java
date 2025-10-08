package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.zk0;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final zk0 f91112a;

    /* renamed from: b, reason: collision with root package name */
    public final String f91113b;

    /* renamed from: c, reason: collision with root package name */
    public final int f91114c;

    /* renamed from: d, reason: collision with root package name */
    public final String f91115d;

    /* renamed from: e, reason: collision with root package name */
    public final String f91116e;

    /* renamed from: f, reason: collision with root package name */
    public long f91117f;

    /* renamed from: g, reason: collision with root package name */
    public long f91118g;

    /* renamed from: h, reason: collision with root package name */
    public String f91119h;

    /* renamed from: i, reason: collision with root package name */
    public String f91120i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f91121j;

    /* renamed from: k, reason: collision with root package name */
    public final a f91122k;

    /* renamed from: l, reason: collision with root package name */
    public final int f91123l;

    public c(zk0 zk0Var, boolean z16, a aVar, int i16) {
        this.f91112a = zk0Var;
        this.f91121j = z16;
        this.f91122k = aVar;
        if (aVar == a.TYPE_FILE) {
            this.f91113b = zk0Var.T;
            this.f91117f = zk0Var.R;
            this.f91120i = zk0Var.f416111u;
            this.f91119h = zk0Var.f416107s;
            this.f91115d = pp1.b.c(zk0Var);
            int i17 = zk0Var.I;
            if (i17 == 3) {
                this.f91114c = vz1.o1.M(zk0Var.K);
            } else {
                this.f91114c = i17;
            }
        } else {
            this.f91113b = zk0Var.T + "_t";
            this.f91120i = zk0Var.f416093m;
            this.f91119h = zk0Var.f416085h;
            this.f91117f = zk0Var.f416118x0;
            this.f91115d = pp1.b.e(zk0Var);
        }
        this.f91116e = this.f91115d + ".temp";
        if (!z16 && (x8.K0(this.f91120i) || x8.K0(this.f91119h))) {
            m2.e("Editor.CdnInfo", "getCdnDataInfo, type recv, cdnDataUrl must not be null!", null);
        }
        if (z16 && x8.K0(this.f91115d)) {
            m2.e("Editor.CdnInfo", "getCdnDataInfo, type send, path must not be null!", null);
        }
        this.f91123l = i16;
    }

    public String toString() {
        return "CdnInfo{dataId='" + this.f91113b + "', dataType=" + this.f91114c + ", path='" + this.f91115d + "', tempPath='" + this.f91116e + "', totalLen=" + this.f91117f + ", cdnUrl='" + this.f91119h + "', cdnKey='" + this.f91120i + "', isSend=" + this.f91121j + ", mediaType=" + this.f91122k + '}';
    }
}
