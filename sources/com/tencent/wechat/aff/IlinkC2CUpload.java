package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CUpload extends f {
    private static final IlinkC2CUpload DEFAULT_INSTANCE = new IlinkC2CUpload();
    private int app_type;
    private IlinkEBizScene biz_scene;
    private String debugip;
    private g file_data;
    private String file_path;
    private int file_type;
    private final boolean[] hasSetFields = new boolean[13];
    private boolean is_storage_mode;
    private boolean need_report;
    private int sns_upload_version;
    private String task_ident;
    private g thumb_filedata;
    private String thumb_filepath;

    public static IlinkC2CUpload create() {
        return new IlinkC2CUpload();
    }

    public static IlinkC2CUpload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CUpload newBuilder() {
        return new IlinkC2CUpload();
    }

    public IlinkC2CUpload build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CUpload)) {
            return false;
        }
        IlinkC2CUpload ilinkC2CUpload = (IlinkC2CUpload) fVar;
        return oy0.f.a(this.task_ident, ilinkC2CUpload.task_ident) && oy0.f.a(Integer.valueOf(this.file_type), Integer.valueOf(ilinkC2CUpload.file_type)) && oy0.f.a(this.file_path, ilinkC2CUpload.file_path) && oy0.f.a(this.thumb_filepath, ilinkC2CUpload.thumb_filepath) && oy0.f.a(this.biz_scene, ilinkC2CUpload.biz_scene) && oy0.f.a(Integer.valueOf(this.app_type), Integer.valueOf(ilinkC2CUpload.app_type)) && oy0.f.a(Boolean.valueOf(this.is_storage_mode), Boolean.valueOf(ilinkC2CUpload.is_storage_mode)) && oy0.f.a(Integer.valueOf(this.sns_upload_version), Integer.valueOf(ilinkC2CUpload.sns_upload_version)) && oy0.f.a(this.file_data, ilinkC2CUpload.file_data) && oy0.f.a(this.thumb_filedata, ilinkC2CUpload.thumb_filedata) && oy0.f.a(this.debugip, ilinkC2CUpload.debugip) && oy0.f.a(Boolean.valueOf(this.need_report), Boolean.valueOf(ilinkC2CUpload.need_report));
    }

    public int getAppType() {
        return this.app_type;
    }

    public IlinkEBizScene getBizScene() {
        return this.hasSetFields[5] ? this.biz_scene : IlinkEBizScene.kC2CScene;
    }

    public String getDebugip() {
        return this.hasSetFields[11] ? this.debugip : "";
    }

    public g getFileData() {
        return this.hasSetFields[9] ? this.file_data : g.f181695b;
    }

    public String getFilePath() {
        return this.hasSetFields[3] ? this.file_path : "";
    }

    public int getFileType() {
        return this.file_type;
    }

    public boolean getIsStorageMode() {
        return this.is_storage_mode;
    }

    public boolean getNeedReport() {
        return this.need_report;
    }

    public int getSnsUploadVersion() {
        return this.sns_upload_version;
    }

    public String getTaskIdent() {
        return this.hasSetFields[1] ? this.task_ident : "";
    }

    public g getThumbFiledata() {
        return this.hasSetFields[10] ? this.thumb_filedata : g.f181695b;
    }

    public String getThumbFilepath() {
        return this.hasSetFields[4] ? this.thumb_filepath : "";
    }

    public boolean hasAppType() {
        return hasFieldNumber(6);
    }

    public boolean hasBizScene() {
        return hasFieldNumber(5);
    }

    public boolean hasDebugip() {
        return hasFieldNumber(11);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFileData() {
        return hasFieldNumber(9);
    }

    public boolean hasFilePath() {
        return hasFieldNumber(3);
    }

    public boolean hasFileType() {
        return hasFieldNumber(2);
    }

    public boolean hasIsStorageMode() {
        return hasFieldNumber(7);
    }

    public boolean hasNeedReport() {
        return hasFieldNumber(12);
    }

    public boolean hasSnsUploadVersion() {
        return hasFieldNumber(8);
    }

    public boolean hasTaskIdent() {
        return hasFieldNumber(1);
    }

    public boolean hasThumbFiledata() {
        return hasFieldNumber(10);
    }

    public boolean hasThumbFilepath() {
        return hasFieldNumber(4);
    }

    public IlinkC2CUpload mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CUpload();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.task_ident;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.file_type);
            }
            String str2 = this.file_path;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.thumb_filepath;
            if (str3 != null && this.hasSetFields[4]) {
                aVar.j(4, str3);
            }
            IlinkEBizScene ilinkEBizScene = this.biz_scene;
            if (ilinkEBizScene != null && this.hasSetFields[5]) {
                aVar.e(5, ilinkEBizScene.value);
            }
            if (this.hasSetFields[6]) {
                aVar.e(6, this.app_type);
            }
            if (this.hasSetFields[7]) {
                aVar.a(7, this.is_storage_mode);
            }
            if (this.hasSetFields[8]) {
                aVar.e(8, this.sns_upload_version);
            }
            g gVar = this.file_data;
            if (gVar != null && this.hasSetFields[9]) {
                aVar.b(9, gVar);
            }
            g gVar2 = this.thumb_filedata;
            if (gVar2 != null && this.hasSetFields[10]) {
                aVar.b(10, gVar2);
            }
            String str4 = this.debugip;
            if (str4 != null && this.hasSetFields[11]) {
                aVar.j(11, str4);
            }
            if (!this.hasSetFields[12]) {
                return 0;
            }
            aVar.a(12, this.need_report);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.task_ident;
            int iJ = (str5 == null || !this.hasSetFields[1]) ? 0 : 0 + gl5.a.j(1, str5);
            if (this.hasSetFields[2]) {
                iJ += gl5.a.e(2, this.file_type);
            }
            String str6 = this.file_path;
            if (str6 != null && this.hasSetFields[3]) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.thumb_filepath;
            if (str7 != null && this.hasSetFields[4]) {
                iJ += gl5.a.j(4, str7);
            }
            IlinkEBizScene ilinkEBizScene2 = this.biz_scene;
            if (ilinkEBizScene2 != null && this.hasSetFields[5]) {
                iJ += gl5.a.e(5, ilinkEBizScene2.value);
            }
            if (this.hasSetFields[6]) {
                iJ += gl5.a.e(6, this.app_type);
            }
            if (this.hasSetFields[7]) {
                iJ += gl5.a.a(7, this.is_storage_mode);
            }
            if (this.hasSetFields[8]) {
                iJ += gl5.a.e(8, this.sns_upload_version);
            }
            g gVar3 = this.file_data;
            if (gVar3 != null && this.hasSetFields[9]) {
                iJ += gl5.a.b(9, gVar3);
            }
            g gVar4 = this.thumb_filedata;
            if (gVar4 != null && this.hasSetFields[10]) {
                iJ += gl5.a.b(10, gVar4);
            }
            String str8 = this.debugip;
            if (str8 != null && this.hasSetFields[11]) {
                iJ += gl5.a.j(11, str8);
            }
            return this.hasSetFields[12] ? iJ + gl5.a.a(12, this.need_report) : iJ;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.task_ident = aVar3.k(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.file_type = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.file_path = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.thumb_filepath = aVar3.k(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.biz_scene = IlinkEBizScene.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.app_type = aVar3.g(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.is_storage_mode = aVar3.c(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.sns_upload_version = aVar3.g(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.file_data = aVar3.d(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.thumb_filedata = aVar3.d(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            case 11:
                this.debugip = aVar3.k(iIntValue);
                this.hasSetFields[11] = true;
                return 0;
            case 12:
                this.need_report = aVar3.c(iIntValue);
                this.hasSetFields[12] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CUpload setAppType(int i16) {
        this.app_type = i16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CUpload setBizScene(IlinkEBizScene ilinkEBizScene) {
        this.biz_scene = ilinkEBizScene;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CUpload setDebugip(String str) {
        this.debugip = str;
        this.hasSetFields[11] = true;
        return this;
    }

    public IlinkC2CUpload setFileData(g gVar) {
        this.file_data = gVar;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkC2CUpload setFilePath(String str) {
        this.file_path = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CUpload setFileType(int i16) {
        this.file_type = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CUpload setIsStorageMode(boolean z16) {
        this.is_storage_mode = z16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CUpload setNeedReport(boolean z16) {
        this.need_report = z16;
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkC2CUpload setSnsUploadVersion(int i16) {
        this.sns_upload_version = i16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkC2CUpload setTaskIdent(String str) {
        this.task_ident = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CUpload setThumbFiledata(g gVar) {
        this.thumb_filedata = gVar;
        this.hasSetFields[10] = true;
        return this;
    }

    public IlinkC2CUpload setThumbFilepath(String str) {
        this.thumb_filepath = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CUpload mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CUpload parseFrom(byte[] bArr) {
        return (IlinkC2CUpload) super.parseFrom(bArr);
    }
}
