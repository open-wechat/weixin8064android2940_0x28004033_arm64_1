package gv;

/* loaded from: classes8.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f256320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(di5.q qVar) {
        super(1);
        this.f256320d = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r5) {
        /*
            r4 = this;
            com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse r5 = (com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r5, r0)
            long r0 = r5.getErrCode()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            di5.q r1 = r4.f256320d
            if (r0 != 0) goto L2e
            long r2 = r5.getErrCode()
            int r0 = (int) r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            byte[] r5 = r5.getData()
            com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo r5 = com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo.parseFrom(r5)
            java.lang.String r2 = "parseFrom(...)"
            kotlin.jvm.internal.o.f(r5, r2)
            r2 = 0
            r1.invoke(r0, r2, r5)
            goto L73
        L2e:
            byte[] r0 = r5.getData()
            if (r0 == 0) goto L51
            byte[] r0 = r5.getData()
            r2 = 0
            if (r0 == 0) goto L45
            int r0 = r0.length
            r3 = 1
            if (r0 != 0) goto L41
            r0 = r3
            goto L42
        L41:
            r0 = r2
        L42:
            if (r0 != r3) goto L45
            r2 = r3
        L45:
            if (r2 == 0) goto L48
            goto L51
        L48:
            byte[] r0 = r5.getData()
            com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo r0 = com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo.parseFrom(r0)
            goto L60
        L51:
            com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo$Builder r0 = com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo.newBuilder()
            r2 = -1
            r0.setPos(r2)
            r0.setSubPos(r2)
            com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo r0 = r0.build()
        L60:
            long r2 = r5.getErrCode()
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r5 = r5.getErrMsg()
            kotlin.jvm.internal.o.d(r0)
            r1.invoke(r2, r5, r0)
        L73:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gv.q0.invoke(java.lang.Object):java.lang.Object");
    }
}
