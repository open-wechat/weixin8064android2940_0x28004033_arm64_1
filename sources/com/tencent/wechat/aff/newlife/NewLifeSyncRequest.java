package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes9.dex */
public class NewLifeSyncRequest extends f {
    private static final NewLifeSyncRequest DEFAULT_INSTANCE = new NewLifeSyncRequest();
    public g client_ai_info;
    public g client_custom_info;
    public FinderSyncClientInfo client_info;
    public FinderSyncClientStatus client_status;
    public EntranceExposeContent entrance_expose_content;
    public g last_buffer;
    public float latitude;
    public int lbs_cache_time;
    public float longitude;
    public LinkedList<String> multi_finder_username;
    public g reliable_notify_buff;
    public BaseRequest BaseRequest = BaseRequest.getDefaultInstance();
    public FinderBaseRequest finder_basereq = FinderBaseRequest.getDefaultInstance();
    public SKBuiltinBuffer_t KeyBuf = new SKBuiltinBuffer_t();
    public String finder_username = "";
    public NewLifeReddotExpose new_life_expose = NewLifeReddotExpose.getDefaultInstance();

    public NewLifeSyncRequest() {
        g gVar = g.f181695b;
        this.client_ai_info = gVar;
        this.client_status = FinderSyncClientStatus.getDefaultInstance();
        this.multi_finder_username = new LinkedList<>();
        this.longitude = 0.0f;
        this.latitude = 0.0f;
        this.entrance_expose_content = EntranceExposeContent.getDefaultInstance();
        this.last_buffer = gVar;
        this.reliable_notify_buff = gVar;
        this.client_info = FinderSyncClientInfo.getDefaultInstance();
        this.lbs_cache_time = 0;
        this.client_custom_info = gVar;
    }

    public static NewLifeSyncRequest create() {
        return new NewLifeSyncRequest();
    }

    public static NewLifeSyncRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static NewLifeSyncRequest newBuilder() {
        return new NewLifeSyncRequest();
    }

    public NewLifeSyncRequest addAllElementMultiFinderUsername(Collection<String> collection) {
        this.multi_finder_username.addAll(collection);
        return this;
    }

    public NewLifeSyncRequest addAllElementMulti_finder_username(Collection<String> collection) {
        this.multi_finder_username.addAll(collection);
        return this;
    }

    public NewLifeSyncRequest addElementMultiFinderUsername(String str) {
        this.multi_finder_username.add(str);
        return this;
    }

    public NewLifeSyncRequest addElementMulti_finder_username(String str) {
        this.multi_finder_username.add(str);
        return this;
    }

    public NewLifeSyncRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof NewLifeSyncRequest)) {
            return false;
        }
        NewLifeSyncRequest newLifeSyncRequest = (NewLifeSyncRequest) fVar;
        return oy0.f.a(this.BaseRequest, newLifeSyncRequest.BaseRequest) && oy0.f.a(this.finder_basereq, newLifeSyncRequest.finder_basereq) && oy0.f.a(this.KeyBuf, newLifeSyncRequest.KeyBuf) && oy0.f.a(this.finder_username, newLifeSyncRequest.finder_username) && oy0.f.a(this.new_life_expose, newLifeSyncRequest.new_life_expose) && oy0.f.a(this.client_ai_info, newLifeSyncRequest.client_ai_info) && oy0.f.a(this.client_status, newLifeSyncRequest.client_status) && oy0.f.a(this.multi_finder_username, newLifeSyncRequest.multi_finder_username) && oy0.f.a(Float.valueOf(this.longitude), Float.valueOf(newLifeSyncRequest.longitude)) && oy0.f.a(Float.valueOf(this.latitude), Float.valueOf(newLifeSyncRequest.latitude)) && oy0.f.a(this.entrance_expose_content, newLifeSyncRequest.entrance_expose_content) && oy0.f.a(this.last_buffer, newLifeSyncRequest.last_buffer) && oy0.f.a(this.reliable_notify_buff, newLifeSyncRequest.reliable_notify_buff) && oy0.f.a(this.client_info, newLifeSyncRequest.client_info) && oy0.f.a(Integer.valueOf(this.lbs_cache_time), Integer.valueOf(newLifeSyncRequest.lbs_cache_time)) && oy0.f.a(this.client_custom_info, newLifeSyncRequest.client_custom_info);
    }

    public BaseRequest getBaseRequest() {
        return this.BaseRequest;
    }

    public g getClientAiInfo() {
        return this.client_ai_info;
    }

    public g getClientCustomInfo() {
        return this.client_custom_info;
    }

    public FinderSyncClientInfo getClientInfo() {
        return this.client_info;
    }

    public FinderSyncClientStatus getClientStatus() {
        return this.client_status;
    }

    public g getClient_ai_info() {
        return this.client_ai_info;
    }

    public g getClient_custom_info() {
        return this.client_custom_info;
    }

    public FinderSyncClientInfo getClient_info() {
        return this.client_info;
    }

    public FinderSyncClientStatus getClient_status() {
        return this.client_status;
    }

    public EntranceExposeContent getEntranceExposeContent() {
        return this.entrance_expose_content;
    }

    public EntranceExposeContent getEntrance_expose_content() {
        return this.entrance_expose_content;
    }

    public FinderBaseRequest getFinderBasereq() {
        return this.finder_basereq;
    }

    public String getFinderUsername() {
        return this.finder_username;
    }

    public FinderBaseRequest getFinder_basereq() {
        return this.finder_basereq;
    }

    public String getFinder_username() {
        return this.finder_username;
    }

    public SKBuiltinBuffer_t getKeyBuf() {
        return this.KeyBuf;
    }

    public g getLastBuffer() {
        return this.last_buffer;
    }

    public g getLast_buffer() {
        return this.last_buffer;
    }

    public float getLatitude() {
        return this.latitude;
    }

    public int getLbsCacheTime() {
        return this.lbs_cache_time;
    }

    public int getLbs_cache_time() {
        return this.lbs_cache_time;
    }

    public float getLongitude() {
        return this.longitude;
    }

    public LinkedList<String> getMultiFinderUsername() {
        return this.multi_finder_username;
    }

    public LinkedList<String> getMulti_finder_username() {
        return this.multi_finder_username;
    }

    public NewLifeReddotExpose getNewLifeExpose() {
        return this.new_life_expose;
    }

    public NewLifeReddotExpose getNew_life_expose() {
        return this.new_life_expose;
    }

    public g getReliableNotifyBuff() {
        return this.reliable_notify_buff;
    }

    public g getReliable_notify_buff() {
        return this.reliable_notify_buff;
    }

    public NewLifeSyncRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new NewLifeSyncRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            BaseRequest baseRequest = this.BaseRequest;
            if (baseRequest != null) {
                aVar.i(1, baseRequest.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            FinderBaseRequest finderBaseRequest = this.finder_basereq;
            if (finderBaseRequest != null) {
                aVar.i(2, finderBaseRequest.computeSize());
                this.finder_basereq.writeFields(aVar);
            }
            SKBuiltinBuffer_t sKBuiltinBuffer_t = this.KeyBuf;
            if (sKBuiltinBuffer_t != null) {
                aVar.i(3, sKBuiltinBuffer_t.computeSize());
                this.KeyBuf.writeFields(aVar);
            }
            String str = this.finder_username;
            if (str != null) {
                aVar.j(4, str);
            }
            NewLifeReddotExpose newLifeReddotExpose = this.new_life_expose;
            if (newLifeReddotExpose != null) {
                aVar.i(5, newLifeReddotExpose.computeSize());
                this.new_life_expose.writeFields(aVar);
            }
            g gVar = this.client_ai_info;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            FinderSyncClientStatus finderSyncClientStatus = this.client_status;
            if (finderSyncClientStatus != null) {
                aVar.i(7, finderSyncClientStatus.computeSize());
                this.client_status.writeFields(aVar);
            }
            aVar.g(8, 1, this.multi_finder_username);
            aVar.d(9, this.longitude);
            aVar.d(10, this.latitude);
            EntranceExposeContent entranceExposeContent = this.entrance_expose_content;
            if (entranceExposeContent != null) {
                aVar.i(11, entranceExposeContent.computeSize());
                this.entrance_expose_content.writeFields(aVar);
            }
            g gVar2 = this.last_buffer;
            if (gVar2 != null) {
                aVar.b(12, gVar2);
            }
            g gVar3 = this.reliable_notify_buff;
            if (gVar3 != null) {
                aVar.b(13, gVar3);
            }
            FinderSyncClientInfo finderSyncClientInfo = this.client_info;
            if (finderSyncClientInfo != null) {
                aVar.i(14, finderSyncClientInfo.computeSize());
                this.client_info.writeFields(aVar);
            }
            aVar.e(15, this.lbs_cache_time);
            g gVar4 = this.client_custom_info;
            if (gVar4 != null) {
                aVar.b(16, gVar4);
            }
            return 0;
        }
        if (i16 == 1) {
            BaseRequest baseRequest2 = this.BaseRequest;
            int i17 = baseRequest2 != null ? gl5.a.i(1, baseRequest2.computeSize()) + 0 : 0;
            FinderBaseRequest finderBaseRequest2 = this.finder_basereq;
            if (finderBaseRequest2 != null) {
                i17 += gl5.a.i(2, finderBaseRequest2.computeSize());
            }
            SKBuiltinBuffer_t sKBuiltinBuffer_t2 = this.KeyBuf;
            if (sKBuiltinBuffer_t2 != null) {
                i17 += gl5.a.i(3, sKBuiltinBuffer_t2.computeSize());
            }
            String str2 = this.finder_username;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            NewLifeReddotExpose newLifeReddotExpose2 = this.new_life_expose;
            if (newLifeReddotExpose2 != null) {
                i17 += gl5.a.i(5, newLifeReddotExpose2.computeSize());
            }
            g gVar5 = this.client_ai_info;
            if (gVar5 != null) {
                i17 += gl5.a.b(6, gVar5);
            }
            FinderSyncClientStatus finderSyncClientStatus2 = this.client_status;
            if (finderSyncClientStatus2 != null) {
                i17 += gl5.a.i(7, finderSyncClientStatus2.computeSize());
            }
            int iG = i17 + gl5.a.g(8, 1, this.multi_finder_username) + gl5.a.d(9, this.longitude) + gl5.a.d(10, this.latitude);
            EntranceExposeContent entranceExposeContent2 = this.entrance_expose_content;
            if (entranceExposeContent2 != null) {
                iG += gl5.a.i(11, entranceExposeContent2.computeSize());
            }
            g gVar6 = this.last_buffer;
            if (gVar6 != null) {
                iG += gl5.a.b(12, gVar6);
            }
            g gVar7 = this.reliable_notify_buff;
            if (gVar7 != null) {
                iG += gl5.a.b(13, gVar7);
            }
            FinderSyncClientInfo finderSyncClientInfo2 = this.client_info;
            if (finderSyncClientInfo2 != null) {
                iG += gl5.a.i(14, finderSyncClientInfo2.computeSize());
            }
            int iE = iG + gl5.a.e(15, this.lbs_cache_time);
            g gVar8 = this.client_custom_info;
            return gVar8 != null ? iE + gl5.a.b(16, gVar8) : iE;
        }
        if (i16 == 2) {
            this.multi_finder_username.clear();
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    BaseRequest baseRequest3 = new BaseRequest();
                    if (bArr != null && bArr.length > 0) {
                        baseRequest3.parseFrom(bArr);
                    }
                    this.BaseRequest = baseRequest3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    FinderBaseRequest finderBaseRequest3 = new FinderBaseRequest();
                    if (bArr2 != null && bArr2.length > 0) {
                        finderBaseRequest3.parseFrom(bArr2);
                    }
                    this.finder_basereq = finderBaseRequest3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    SKBuiltinBuffer_t sKBuiltinBuffer_t3 = new SKBuiltinBuffer_t();
                    if (bArr3 != null && bArr3.length > 0) {
                        sKBuiltinBuffer_t3.parseFrom(bArr3);
                    }
                    this.KeyBuf = sKBuiltinBuffer_t3;
                }
                return 0;
            case 4:
                this.finder_username = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    NewLifeReddotExpose newLifeReddotExpose3 = new NewLifeReddotExpose();
                    if (bArr4 != null && bArr4.length > 0) {
                        newLifeReddotExpose3.parseFrom(bArr4);
                    }
                    this.new_life_expose = newLifeReddotExpose3;
                }
                return 0;
            case 6:
                this.client_ai_info = aVar3.d(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    FinderSyncClientStatus finderSyncClientStatus3 = new FinderSyncClientStatus();
                    if (bArr5 != null && bArr5.length > 0) {
                        finderSyncClientStatus3.parseFrom(bArr5);
                    }
                    this.client_status = finderSyncClientStatus3;
                }
                return 0;
            case 8:
                this.multi_finder_username.add(aVar3.k(iIntValue));
                return 0;
            case 9:
                this.longitude = aVar3.f(iIntValue);
                return 0;
            case 10:
                this.latitude = aVar3.f(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    EntranceExposeContent entranceExposeContent3 = new EntranceExposeContent();
                    if (bArr6 != null && bArr6.length > 0) {
                        entranceExposeContent3.parseFrom(bArr6);
                    }
                    this.entrance_expose_content = entranceExposeContent3;
                }
                return 0;
            case 12:
                this.last_buffer = aVar3.d(iIntValue);
                return 0;
            case 13:
                this.reliable_notify_buff = aVar3.d(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    FinderSyncClientInfo finderSyncClientInfo3 = new FinderSyncClientInfo();
                    if (bArr7 != null && bArr7.length > 0) {
                        finderSyncClientInfo3.parseFrom(bArr7);
                    }
                    this.client_info = finderSyncClientInfo3;
                }
                return 0;
            case 15:
                this.lbs_cache_time = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.client_custom_info = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    public NewLifeSyncRequest setBaseRequest(BaseRequest baseRequest) {
        this.BaseRequest = baseRequest;
        return this;
    }

    public NewLifeSyncRequest setClientAiInfo(g gVar) {
        this.client_ai_info = gVar;
        return this;
    }

    public NewLifeSyncRequest setClientCustomInfo(g gVar) {
        this.client_custom_info = gVar;
        return this;
    }

    public NewLifeSyncRequest setClientInfo(FinderSyncClientInfo finderSyncClientInfo) {
        this.client_info = finderSyncClientInfo;
        return this;
    }

    public NewLifeSyncRequest setClientStatus(FinderSyncClientStatus finderSyncClientStatus) {
        this.client_status = finderSyncClientStatus;
        return this;
    }

    public NewLifeSyncRequest setClient_ai_info(g gVar) {
        this.client_ai_info = gVar;
        return this;
    }

    public NewLifeSyncRequest setClient_custom_info(g gVar) {
        this.client_custom_info = gVar;
        return this;
    }

    public NewLifeSyncRequest setClient_info(FinderSyncClientInfo finderSyncClientInfo) {
        this.client_info = finderSyncClientInfo;
        return this;
    }

    public NewLifeSyncRequest setClient_status(FinderSyncClientStatus finderSyncClientStatus) {
        this.client_status = finderSyncClientStatus;
        return this;
    }

    public NewLifeSyncRequest setEntranceExposeContent(EntranceExposeContent entranceExposeContent) {
        this.entrance_expose_content = entranceExposeContent;
        return this;
    }

    public NewLifeSyncRequest setEntrance_expose_content(EntranceExposeContent entranceExposeContent) {
        this.entrance_expose_content = entranceExposeContent;
        return this;
    }

    public NewLifeSyncRequest setFinderBasereq(FinderBaseRequest finderBaseRequest) {
        this.finder_basereq = finderBaseRequest;
        return this;
    }

    public NewLifeSyncRequest setFinderUsername(String str) {
        this.finder_username = str;
        return this;
    }

    public NewLifeSyncRequest setFinder_basereq(FinderBaseRequest finderBaseRequest) {
        this.finder_basereq = finderBaseRequest;
        return this;
    }

    public NewLifeSyncRequest setFinder_username(String str) {
        this.finder_username = str;
        return this;
    }

    public NewLifeSyncRequest setKeyBuf(SKBuiltinBuffer_t sKBuiltinBuffer_t) {
        this.KeyBuf = sKBuiltinBuffer_t;
        return this;
    }

    public NewLifeSyncRequest setLastBuffer(g gVar) {
        this.last_buffer = gVar;
        return this;
    }

    public NewLifeSyncRequest setLast_buffer(g gVar) {
        this.last_buffer = gVar;
        return this;
    }

    public NewLifeSyncRequest setLatitude(float f16) {
        this.latitude = f16;
        return this;
    }

    public NewLifeSyncRequest setLbsCacheTime(int i16) {
        this.lbs_cache_time = i16;
        return this;
    }

    public NewLifeSyncRequest setLbs_cache_time(int i16) {
        this.lbs_cache_time = i16;
        return this;
    }

    public NewLifeSyncRequest setLongitude(float f16) {
        this.longitude = f16;
        return this;
    }

    public NewLifeSyncRequest setMultiFinderUsername(LinkedList<String> linkedList) {
        this.multi_finder_username = linkedList;
        return this;
    }

    public NewLifeSyncRequest setMulti_finder_username(LinkedList<String> linkedList) {
        this.multi_finder_username = linkedList;
        return this;
    }

    public NewLifeSyncRequest setNewLifeExpose(NewLifeReddotExpose newLifeReddotExpose) {
        this.new_life_expose = newLifeReddotExpose;
        return this;
    }

    public NewLifeSyncRequest setNew_life_expose(NewLifeReddotExpose newLifeReddotExpose) {
        this.new_life_expose = newLifeReddotExpose;
        return this;
    }

    public NewLifeSyncRequest setReliableNotifyBuff(g gVar) {
        this.reliable_notify_buff = gVar;
        return this;
    }

    public NewLifeSyncRequest setReliable_notify_buff(g gVar) {
        this.reliable_notify_buff = gVar;
        return this;
    }

    public NewLifeSyncRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public NewLifeSyncRequest parseFrom(byte[] bArr) {
        return (NewLifeSyncRequest) super.parseFrom(bArr);
    }
}
