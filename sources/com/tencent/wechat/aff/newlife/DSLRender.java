package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class DSLRender extends f {
    private static final DSLRender DEFAULT_INSTANCE = new DSLRender();
    public FinderTabTipsDSLRenderTmpl render = FinderTabTipsDSLRenderTmpl.getDefaultInstance();

    public static DSLRender create() {
        return new DSLRender();
    }

    public static DSLRender getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static DSLRender newBuilder() {
        return new DSLRender();
    }

    public DSLRender build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof DSLRender) && oy0.f.a(this.render, ((DSLRender) fVar).render);
    }

    public FinderTabTipsDSLRenderTmpl getRender() {
        return this.render;
    }

    public DSLRender mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new DSLRender();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            FinderTabTipsDSLRenderTmpl finderTabTipsDSLRenderTmpl = this.render;
            if (finderTabTipsDSLRenderTmpl != null) {
                aVar.i(1, finderTabTipsDSLRenderTmpl.computeSize());
                this.render.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            FinderTabTipsDSLRenderTmpl finderTabTipsDSLRenderTmpl2 = this.render;
            if (finderTabTipsDSLRenderTmpl2 != null) {
                return 0 + gl5.a.i(1, finderTabTipsDSLRenderTmpl2.computeSize());
            }
            return 0;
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
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FinderTabTipsDSLRenderTmpl finderTabTipsDSLRenderTmpl3 = new FinderTabTipsDSLRenderTmpl();
            if (bArr != null && bArr.length > 0) {
                finderTabTipsDSLRenderTmpl3.parseFrom(bArr);
            }
            this.render = finderTabTipsDSLRenderTmpl3;
        }
        return 0;
    }

    public DSLRender setRender(FinderTabTipsDSLRenderTmpl finderTabTipsDSLRenderTmpl) {
        this.render = finderTabTipsDSLRenderTmpl;
        return this;
    }

    public DSLRender mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public DSLRender parseFrom(byte[] bArr) {
        return (DSLRender) super.parseFrom(bArr);
    }
}
