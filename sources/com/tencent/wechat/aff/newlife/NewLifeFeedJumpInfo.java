package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class NewLifeFeedJumpInfo extends f {
    private static final NewLifeFeedJumpInfo DEFAULT_INSTANCE = new NewLifeFeedJumpInfo();
    public String feed_id = "";
    public LinkedList<g> jump_infos = new LinkedList<>();

    public static NewLifeFeedJumpInfo create() {
        return new NewLifeFeedJumpInfo();
    }

    public static NewLifeFeedJumpInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static NewLifeFeedJumpInfo newBuilder() {
        return new NewLifeFeedJumpInfo();
    }

    public NewLifeFeedJumpInfo addAllElementJumpInfos(Collection<g> collection) {
        this.jump_infos.addAll(collection);
        return this;
    }

    public NewLifeFeedJumpInfo addAllElementJump_infos(Collection<g> collection) {
        this.jump_infos.addAll(collection);
        return this;
    }

    public NewLifeFeedJumpInfo addElementJumpInfos(g gVar) {
        this.jump_infos.add(gVar);
        return this;
    }

    public NewLifeFeedJumpInfo addElementJump_infos(g gVar) {
        this.jump_infos.add(gVar);
        return this;
    }

    public NewLifeFeedJumpInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof NewLifeFeedJumpInfo)) {
            return false;
        }
        NewLifeFeedJumpInfo newLifeFeedJumpInfo = (NewLifeFeedJumpInfo) fVar;
        return oy0.f.a(this.feed_id, newLifeFeedJumpInfo.feed_id) && oy0.f.a(this.jump_infos, newLifeFeedJumpInfo.jump_infos);
    }

    public String getFeedId() {
        return this.feed_id;
    }

    public String getFeed_id() {
        return this.feed_id;
    }

    public LinkedList<g> getJumpInfos() {
        return this.jump_infos;
    }

    public LinkedList<g> getJump_infos() {
        return this.jump_infos;
    }

    public NewLifeFeedJumpInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new NewLifeFeedJumpInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.feed_id;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 6, this.jump_infos);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.feed_id;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 6, this.jump_infos);
        }
        if (i16 == 2) {
            this.jump_infos.clear();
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
        if (iIntValue == 1) {
            this.feed_id = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.jump_infos.add(aVar3.d(iIntValue));
        return 0;
    }

    public NewLifeFeedJumpInfo setFeedId(String str) {
        this.feed_id = str;
        return this;
    }

    public NewLifeFeedJumpInfo setFeed_id(String str) {
        this.feed_id = str;
        return this;
    }

    public NewLifeFeedJumpInfo setJumpInfos(LinkedList<g> linkedList) {
        this.jump_infos = linkedList;
        return this;
    }

    public NewLifeFeedJumpInfo setJump_infos(LinkedList<g> linkedList) {
        this.jump_infos = linkedList;
        return this;
    }

    public NewLifeFeedJumpInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public NewLifeFeedJumpInfo parseFrom(byte[] bArr) {
        return (NewLifeFeedJumpInfo) super.parseFrom(bArr);
    }
}
