package xq0;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class aa extends x9 {
    @Override // xq0.x9
    public boolean A(int i16) {
        ArrayList arrayList = this.f426836f;
        if (i16 >= 0 && i16 < arrayList.size()) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i16);
            if (oVar != null) {
                return oVar.f261968m;
            }
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("ShootComposingParticipateTemplateAdapter", "getTemplateIsAIGC - invalid position: " + i16, null);
        return false;
    }

    @Override // xq0.x9
    public boolean C(int i16) {
        ArrayList arrayList = this.f426836f;
        if (i16 >= 0 && i16 < arrayList.size()) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i16);
            if (oVar != null) {
                return oVar.f261964i;
            }
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("ShootComposingParticipateTemplateAdapter", "getTemplateIsFavorite - invalid position: " + i16, null);
        return false;
    }

    @Override // xq0.x9
    public com.tencent.mm.protobuf.g F(int i16) {
        ArrayList arrayList = this.f426836f;
        boolean z16 = false;
        if (i16 >= 0 && i16 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i16);
            if (oVar != null) {
                return oVar.f261963h;
            }
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.e("ShootComposingParticipateTemplateAdapter", "invalid position: " + i16, null);
        return null;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f426836f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        fa holder = (fa) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        v(i16, holder);
    }

    @Override // xq0.x9
    public int w(int i16) {
        return i16;
    }

    @Override // xq0.x9
    public int x(int i16) {
        return i16;
    }

    @Override // xq0.x9
    public String y(int i16) {
        ArrayList arrayList = this.f426836f;
        boolean z16 = false;
        if (i16 >= 0 && i16 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            hi3.o oVar = (hi3.o) ph5.n0.Y(arrayList, i16);
            if (oVar != null) {
                return oVar.f261957b;
            }
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.e("ShootComposingParticipateTemplateAdapter", "invalid position: " + i16, null);
        return null;
    }
}
