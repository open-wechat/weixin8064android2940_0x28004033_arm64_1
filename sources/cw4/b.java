package cw4;

import com.tencent.mm.udr.api.WxUdrResource;
import ht4.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public class b extends a {
    public static final e0 D1 = a.initAutoDBInfo(b.class);

    @Override // cw4.a, ht4.f0
    public e0 getDBInfo() {
        return null;
    }

    public WxUdrResource y0() {
        WxUdrResource wxUdrResource = new WxUdrResource();
        String str = this.field_projectId;
        o.g(str, "<set-?>");
        wxUdrResource.f184878d = str;
        String str2 = this.field_name;
        o.g(str2, "<set-?>");
        wxUdrResource.f184879e = str2;
        wxUdrResource.version = this.field_version;
        wxUdrResource.url = this.field_url;
        String str3 = this.field_md5;
        o.g(str3, "<set-?>");
        wxUdrResource.f184882h = str3;
        wxUdrResource.size = this.field_size;
        String str4 = this.field_path;
        o.g(str4, "<set-?>");
        wxUdrResource.f184884m = str4;
        wxUdrResource.postPath = this.field_postPath;
        wxUdrResource.category = this.field_category;
        wxUdrResource.type = this.field_type;
        wxUdrResource.createTime = this.field_createTime;
        wxUdrResource.updateTime = this.field_updateTime;
        wxUdrResource.extId = this.field_extId;
        wxUdrResource.signatureKey = this.field_signatureKey;
        wxUdrResource.fileKey = this.field_fileKey;
        String str5 = this.field_key;
        o.g(str5, "<set-?>");
        wxUdrResource.f184893v = str5;
        wxUdrResource.expireTime = this.field_expireTime;
        wxUdrResource.extInfo = this.field_extInfo;
        wxUdrResource.specifiedExtInfo = this.field_specifiedExtInfo;
        wxUdrResource.virtualPath = this.field_virtualPath;
        wxUdrResource.storageType = this.field_storageType;
        wxUdrResource.uinMd5 = this.field_uinMd5;
        wxUdrResource.D = this.field_encryptAlgo;
        wxUdrResource.encryptFileSize = this.field_encryptFileSize;
        wxUdrResource.encryptMd5 = this.field_encryptMd5;
        wxUdrResource.G = this.field_encryptKey;
        wxUdrResource.H = this.field_encryptIv;
        wxUdrResource.I = this.field_encryptTag;
        wxUdrResource.f184877J = this.field_encryptAad;
        return wxUdrResource;
    }
}
