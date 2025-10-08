package bd0;

/* loaded from: classes12.dex */
public final class y0 {
    public y0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(io.flutter.embedding.engine.FlutterEngine r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof bd0.w0
            if (r0 == 0) goto L13
            r0 = r8
            bd0.w0 r0 = (bd0.w0) r0
            int r1 = r0.f14447g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14447g = r1
            goto L18
        L13:
            bd0.w0 r0 = new bd0.w0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f14445e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f14447g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r7 = r0.f14444d
            io.flutter.embedding.engine.FlutterEngine r7 = (io.flutter.embedding.engine.FlutterEngine) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 != 0) goto L3b
            return r3
        L3b:
            android.os.Looper r8 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            boolean r8 = kotlin.jvm.internal.o.b(r8, r2)
            if (r8 == 0) goto L4d
            r7.destroy()
            goto L65
        L4d:
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            bd0.x0 r2 = new bd0.x0
            r5 = 0
            r2.<init>(r7, r5)
            r0.f14444d = r7
            r0.f14447g = r4
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r2, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            r7.destroyInAnyThread()
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.y0.a(io.flutter.embedding.engine.FlutterEngine, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof bd0.u0
            if (r0 == 0) goto L13
            r0 = r10
            bd0.u0 r0 = (bd0.u0) r0
            int r1 = r0.f14438h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14438h = r1
            goto L18
        L13:
            bd0.u0 r0 = new bd0.u0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f14436f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f14438h
            java.lang.String r3 = "MicroMsg.MMFlutterEngine"
            java.lang.String r4 = ", engine="
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 != r5) goto L35
            java.lang.Object r9 = r0.f14435e
            kotlin.jvm.internal.h0 r9 = (kotlin.jvm.internal.h0) r9
            java.lang.Object r0 = r0.f14434d
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r0
            goto L9b
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r10)
            android.os.Looper r10 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            boolean r10 = kotlin.jvm.internal.o.b(r10, r2)
            if (r10 == 0) goto L7f
            java.lang.String r10 = "engineKey"
            kotlin.jvm.internal.o.g(r9, r10)
            io.flutter.embedding.engine.FlutterEngineCache r10 = io.flutter.embedding.engine.FlutterEngineCache.getInstance()
            io.flutter.embedding.engine.FlutterEngine r10 = r10.get(r9)
            io.flutter.embedding.engine.FlutterEngineCache r0 = io.flutter.embedding.engine.FlutterEngineCache.getInstance()
            r0.remove(r9)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "clear: engineId="
            r0.<init>(r1)
            r0.append(r9)
            r0.append(r4)
            r0.append(r10)
            java.lang.String r9 = r0.toString()
            io.flutter.Log.i(r3, r9)
            if (r10 == 0) goto Lbd
            r10.destroy()
            goto Lbd
        L7f:
            kotlin.jvm.internal.h0 r10 = new kotlin.jvm.internal.h0
            r10.<init>()
            kotlinx.coroutines.o0 r2 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r2 = kotlinx.coroutines.internal.b0.f293133a
            bd0.v0 r6 = new bd0.v0
            r7 = 0
            r6.<init>(r10, r9, r7)
            r0.f14434d = r9
            r0.f14435e = r10
            r0.f14438h = r5
            java.lang.Object r0 = kotlinx.coroutines.l.g(r2, r6, r0)
            if (r0 != r1) goto L9b
            return r1
        L9b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "clear: other thread engineId="
            r0.<init>(r1)
            r0.append(r9)
            r0.append(r4)
            java.lang.Object r9 = r10.f292782d
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            io.flutter.Log.i(r3, r9)
            java.lang.Object r9 = r10.f292782d
            io.flutter.embedding.engine.FlutterEngine r9 = (io.flutter.embedding.engine.FlutterEngine) r9
            if (r9 == 0) goto Lbd
            r9.destroyInAnyThread()
        Lbd:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.y0.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
