package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class TagInfo extends f {
    public String appid;
    public Color color;
    public String desc;
    public int score;
    public int type;

    public static final TagInfo create() {
        return new TagInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof TagInfo)) {
            return false;
        }
        TagInfo tagInfo = (TagInfo) fVar;
        return oy0.f.a(this.desc, tagInfo.desc) && oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(tagInfo.type)) && oy0.f.a(Integer.valueOf(this.score), Integer.valueOf(tagInfo.score)) && oy0.f.a(this.appid, tagInfo.appid) && oy0.f.a(this.color, tagInfo.color);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.desc;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.type);
            aVar.e(3, this.score);
            String str2 = this.appid;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            Color color = this.color;
            if (color != null) {
                aVar.i(5, color.computeSize());
                this.color.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.desc;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.type) + gl5.a.e(3, this.score);
            String str4 = this.appid;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            Color color2 = this.color;
            return color2 != null ? iJ + gl5.a.i(5, color2.computeSize()) : iJ;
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
        TagInfo tagInfo = (TagInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tagInfo.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            tagInfo.type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            tagInfo.score = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            tagInfo.appid = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            Color color3 = new Color();
            if (bArr != null && bArr.length > 0) {
                color3.parseFrom(bArr);
            }
            tagInfo.color = color3;
        }
        return 0;
    }

    public TagInfo setAppid(String str) {
        this.appid = str;
        return this;
    }

    public TagInfo setColor(Color color) {
        this.color = color;
        return this;
    }

    public TagInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public TagInfo setScore(int i16) {
        this.score = i16;
        return this;
    }

    public TagInfo setType(int i16) {
        this.type = i16;
        return this;
    }
}
