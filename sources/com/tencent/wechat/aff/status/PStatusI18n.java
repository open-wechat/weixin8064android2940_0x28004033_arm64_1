package com.tencent.wechat.aff.status;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class PStatusI18n extends f {
    private static final PStatusI18n DEFAULT_INSTANCE = new PStatusI18n();
    public String locale = "";
    public String text = "";

    public static PStatusI18n create() {
        return new PStatusI18n();
    }

    public static PStatusI18n getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static PStatusI18n newBuilder() {
        return new PStatusI18n();
    }

    public PStatusI18n build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof PStatusI18n)) {
            return false;
        }
        PStatusI18n pStatusI18n = (PStatusI18n) fVar;
        return oy0.f.a(this.locale, pStatusI18n.locale) && oy0.f.a(this.text, pStatusI18n.text);
    }

    public String getLocale() {
        return this.locale;
    }

    public String getText() {
        return this.text;
    }

    public PStatusI18n mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new PStatusI18n();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.locale;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.text;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.locale;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.text;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
        if (iIntValue == 1) {
            this.locale = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.text = aVar3.k(iIntValue);
        return 0;
    }

    public PStatusI18n setLocale(String str) {
        this.locale = str;
        return this;
    }

    public PStatusI18n setText(String str) {
        this.text = str;
        return this;
    }

    public PStatusI18n mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public PStatusI18n parseFrom(byte[] bArr) {
        return (PStatusI18n) super.parseFrom(bArr);
    }
}
