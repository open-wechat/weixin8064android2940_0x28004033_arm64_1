package oy2;

import ht4.e0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import y20.l;

/* loaded from: classes8.dex */
public final class b extends a implements l {
    public static final e0 J1 = a.initAutoDBInfo(a.class);
    private List<? extends Map<String, String>> field_extInfo;

    public byte[] D0() {
        return this.field_diffEncryptIv;
    }

    public byte[] E0() {
        return this.field_diffEncryptKey;
    }

    public String F0() {
        return this.field_diffEncryptMd5;
    }

    public byte[] G0() {
        return this.field_diffEncryptTag;
    }

    public byte[] I0() {
        return this.field_encryptAad;
    }

    public int J0() {
        return this.field_encryptAlgo;
    }

    public byte[] K0() {
        return this.field_encryptIv;
    }

    public byte[] L0() {
        return this.field_encryptKey;
    }

    public String O0() {
        return this.field_encryptMd5;
    }

    public byte[] P0() {
        return this.field_encryptTag;
    }

    public List Q0() {
        return this.field_extInfo;
    }

    public String R0() {
        String field_projectId = this.field_projectId;
        o.f(field_projectId, "field_projectId");
        return field_projectId;
    }

    public long S0() {
        return this.field_resourceExpireTime;
    }

    public String V0() {
        String field_resourceName = this.field_resourceName;
        o.f(field_resourceName, "field_resourceName");
        return field_resourceName;
    }

    public int W0() {
        return this.field_resourceSize;
    }

    public int Y0() {
        return this.field_resourceStoreType;
    }

    public int Z0() {
        return this.field_resourceType;
    }

    public int c1() {
        return this.field_resourceVersion;
    }

    public String d1() {
        String field_url = this.field_url;
        o.f(field_url, "field_url");
        return field_url;
    }

    public long e1() {
        return this.field_encryptFileSize;
    }

    public final void f1(List list) {
        this.field_extInfo = list;
    }

    public long getCreateTime() {
        return this.field_createTime;
    }

    @Override // oy2.a, ht4.f0
    public e0 getDBInfo() {
        e0 info = J1;
        o.f(info, "info");
        return info;
    }

    public String getMd5() {
        String field_md5 = this.field_md5;
        o.f(field_md5, "field_md5");
        return field_md5;
    }

    public byte[] y0() {
        return this.field_diffEncryptAad;
    }
}
