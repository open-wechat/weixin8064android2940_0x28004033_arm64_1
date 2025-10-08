package kv4;

import android.graphics.Rect;
import com.google.protobuf.k8;
import kotlin.jvm.internal.o;
import l65.j;
import lv4.m0;
import lv4.n;
import lv4.u;
import lv4.v;
import lv4.x;
import lv4.y;

/* loaded from: classes13.dex */
public abstract class a {
    public static final y a(Rect toProto) {
        o.h(toProto, "$this$toProto");
        x builder = y.f301107i.toBuilder();
        builder.f301103d = toProto.left;
        builder.onChanged();
        builder.f301104e = toProto.top;
        builder.onChanged();
        builder.f301105f = toProto.right;
        builder.onChanged();
        builder.f301106g = toProto.bottom;
        builder.onChanged();
        y yVarBuildPartial = builder.buildPartial();
        if (yVarBuildPartial.isInitialized()) {
            return yVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) yVarBuildPartial);
    }

    public static final Rect b(y toRect) {
        o.h(toRect, "$this$toRect");
        return new Rect(toRect.f301109d, toRect.f301110e, toRect.f301111f, toRect.f301112g);
    }

    public static final f c(j toTrackProto) {
        o.h(toTrackProto, "$this$toTrackProto");
        f fVar = new f();
        long j16 = toTrackProto.f296188c;
        m0 m0Var = (m0) fVar.a();
        m0Var.f300981d = j16;
        m0Var.onChanged();
        String value = toTrackProto.f296186a;
        o.h(value, "value");
        m0 m0Var2 = (m0) fVar.a();
        m0Var2.getClass();
        m0Var2.f300982e = value;
        m0Var2.onChanged();
        m0 m0Var3 = (m0) fVar.a();
        int i16 = toTrackProto.f296187b;
        u uVar = i16 != 1 ? i16 != 2 ? i16 != 3 ? u.UnknownType : u.Audio : u.Video : u.Image;
        m0Var3.getClass();
        m0Var3.f300983f = uVar.getNumber();
        m0Var3.onChanged();
        fVar.f(new e(toTrackProto.f296189d, toTrackProto.f296190e));
        fVar.g(new e(toTrackProto.f296191f, toTrackProto.f296192g));
        float f16 = toTrackProto.f296193h;
        m0 m0Var4 = (m0) fVar.a();
        m0Var4.f300994t = f16;
        m0Var4.onChanged();
        float f17 = toTrackProto.f296194i;
        m0 m0Var5 = (m0) fVar.a();
        m0Var5.f300992r = f17;
        m0Var5.onChanged();
        int i17 = toTrackProto.f296198m;
        m0 m0Var6 = (m0) fVar.a();
        m0Var6.f300993s = i17;
        m0Var6.onChanged();
        long j17 = toTrackProto.f296195j;
        m0 m0Var7 = (m0) fVar.a();
        m0Var7.f300988n = j17;
        m0Var7.onChanged();
        int i18 = toTrackProto.f296196k;
        int i19 = toTrackProto.f296197l;
        m0 m0Var8 = (m0) fVar.a();
        m0Var8.f300989o = i18;
        m0Var8.onChanged();
        m0 m0Var9 = (m0) fVar.a();
        m0Var9.f300990p = i19;
        m0Var9.onChanged();
        Rect value2 = toTrackProto.f296200o;
        o.h(value2, "value");
        n cropInfoBuilder = fVar.f294320b;
        o.c(cropInfoBuilder, "cropInfoBuilder");
        cropInfoBuilder.f300999d = a(value2);
        cropInfoBuilder.onChanged();
        m0 m0Var10 = (m0) fVar.a();
        lv4.o oVarBuild = fVar.f294320b.build();
        m0Var10.getClass();
        m0Var10.f300995u = oVarBuild;
        m0Var10.onChanged();
        Rect value3 = toTrackProto.f296199n;
        o.h(value3, "value");
        n cropInfoBuilder2 = fVar.f294320b;
        o.c(cropInfoBuilder2, "cropInfoBuilder");
        cropInfoBuilder2.f301000e = a(value3);
        cropInfoBuilder2.onChanged();
        m0 m0Var11 = (m0) fVar.a();
        lv4.o oVarBuild2 = fVar.f294320b.build();
        m0Var11.getClass();
        m0Var11.f300995u = oVarBuild2;
        m0Var11.onChanged();
        if (toTrackProto.f296201p) {
            v vVar = v.Custom;
            fVar.e(1);
        }
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final l65.w d(lv4.i r18, com.tencent.mm.timelineedit.TimelineEditor r19) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kv4.a.d(lv4.i, com.tencent.mm.timelineedit.TimelineEditor):l65.w");
    }
}
