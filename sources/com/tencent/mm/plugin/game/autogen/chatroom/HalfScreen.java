package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes9.dex */
public class HalfScreen extends f {
    public int screen_height_dp;
    public float screen_height_percent;
    public int type;

    public static final HalfScreen create() {
        return new HalfScreen();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof HalfScreen)) {
            return false;
        }
        HalfScreen halfScreen = (HalfScreen) fVar;
        return oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(halfScreen.type)) && oy0.f.a(Integer.valueOf(this.screen_height_dp), Integer.valueOf(halfScreen.screen_height_dp)) && oy0.f.a(Float.valueOf(this.screen_height_percent), Float.valueOf(halfScreen.screen_height_percent));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.type);
            aVar.e(2, this.screen_height_dp);
            aVar.d(3, this.screen_height_percent);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.type) + 0 + gl5.a.e(2, this.screen_height_dp) + gl5.a.d(3, this.screen_height_percent);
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
        HalfScreen halfScreen = (HalfScreen) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            halfScreen.type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            halfScreen.screen_height_dp = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        halfScreen.screen_height_percent = aVar3.f(iIntValue);
        return 0;
    }

    public HalfScreen setScreen_height_dp(int i16) {
        this.screen_height_dp = i16;
        return this;
    }

    public HalfScreen setScreen_height_percent(float f16) {
        this.screen_height_percent = f16;
        return this;
    }

    public HalfScreen setType(int i16) {
        this.type = i16;
        return this;
    }
}
