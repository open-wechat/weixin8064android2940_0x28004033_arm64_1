package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class ResourceRequestInfo extends f {
    private static final ResourceRequestInfo DEFAULT_INSTANCE = new ResourceRequestInfo();
    private g app_req;
    private final boolean[] hasSetFields = new boolean[7];
    private boolean limit_flow;
    private boolean limit_frequency;
    private int retry_count;
    private ResourceRequestScene scene;
    private int timeout_ms;

    public static ResourceRequestInfo create() {
        return new ResourceRequestInfo();
    }

    public static ResourceRequestInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static ResourceRequestInfo newBuilder() {
        return new ResourceRequestInfo();
    }

    public ResourceRequestInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ResourceRequestInfo)) {
            return false;
        }
        ResourceRequestInfo resourceRequestInfo = (ResourceRequestInfo) fVar;
        return oy0.f.a(this.app_req, resourceRequestInfo.app_req) && oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(resourceRequestInfo.timeout_ms)) && oy0.f.a(Integer.valueOf(this.retry_count), Integer.valueOf(resourceRequestInfo.retry_count)) && oy0.f.a(Boolean.valueOf(this.limit_flow), Boolean.valueOf(resourceRequestInfo.limit_flow)) && oy0.f.a(Boolean.valueOf(this.limit_frequency), Boolean.valueOf(resourceRequestInfo.limit_frequency)) && oy0.f.a(this.scene, resourceRequestInfo.scene);
    }

    public g getAppReq() {
        return this.hasSetFields[1] ? this.app_req : g.f181695b;
    }

    public boolean getLimitFlow() {
        return this.limit_flow;
    }

    public boolean getLimitFrequency() {
        return this.limit_frequency;
    }

    public int getRetryCount() {
        return this.retry_count;
    }

    public ResourceRequestScene getScene() {
        return this.hasSetFields[6] ? this.scene : ResourceRequestScene.kNormal;
    }

    public int getTimeoutMs() {
        return this.timeout_ms;
    }

    public boolean hasAppReq() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLimitFlow() {
        return hasFieldNumber(4);
    }

    public boolean hasLimitFrequency() {
        return hasFieldNumber(5);
    }

    public boolean hasRetryCount() {
        return hasFieldNumber(3);
    }

    public boolean hasScene() {
        return hasFieldNumber(6);
    }

    public boolean hasTimeoutMs() {
        return hasFieldNumber(2);
    }

    public ResourceRequestInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new ResourceRequestInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.app_req;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.timeout_ms);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.retry_count);
            }
            if (this.hasSetFields[4]) {
                aVar.a(4, this.limit_flow);
            }
            if (this.hasSetFields[5]) {
                aVar.a(5, this.limit_frequency);
            }
            ResourceRequestScene resourceRequestScene = this.scene;
            if (resourceRequestScene != null && this.hasSetFields[6]) {
                aVar.e(6, resourceRequestScene.value);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar2 = this.app_req;
            if (gVar2 != null && this.hasSetFields[1]) {
                iA = 0 + gl5.a.b(1, gVar2);
            }
            if (this.hasSetFields[2]) {
                iA += gl5.a.e(2, this.timeout_ms);
            }
            if (this.hasSetFields[3]) {
                iA += gl5.a.e(3, this.retry_count);
            }
            if (this.hasSetFields[4]) {
                iA += gl5.a.a(4, this.limit_flow);
            }
            if (this.hasSetFields[5]) {
                iA += gl5.a.a(5, this.limit_frequency);
            }
            ResourceRequestScene resourceRequestScene2 = this.scene;
            return (resourceRequestScene2 == null || !this.hasSetFields[6]) ? iA : iA + gl5.a.e(6, resourceRequestScene2.value);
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
                this.app_req = aVar3.d(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.timeout_ms = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.retry_count = aVar3.g(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.limit_flow = aVar3.c(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.limit_frequency = aVar3.c(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.scene = ResourceRequestScene.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    public ResourceRequestInfo setAppReq(g gVar) {
        this.app_req = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public ResourceRequestInfo setLimitFlow(boolean z16) {
        this.limit_flow = z16;
        this.hasSetFields[4] = true;
        return this;
    }

    public ResourceRequestInfo setLimitFrequency(boolean z16) {
        this.limit_frequency = z16;
        this.hasSetFields[5] = true;
        return this;
    }

    public ResourceRequestInfo setRetryCount(int i16) {
        this.retry_count = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public ResourceRequestInfo setScene(ResourceRequestScene resourceRequestScene) {
        this.scene = resourceRequestScene;
        this.hasSetFields[6] = true;
        return this;
    }

    public ResourceRequestInfo setTimeoutMs(int i16) {
        this.timeout_ms = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public ResourceRequestInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public ResourceRequestInfo parseFrom(byte[] bArr) {
        return (ResourceRequestInfo) super.parseFrom(bArr);
    }
}
