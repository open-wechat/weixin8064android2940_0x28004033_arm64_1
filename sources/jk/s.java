package jk;

import android.media.AudioDeviceInfo;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f280472d;

    /* renamed from: e */
    public /* synthetic */ Object f280473e;

    /* renamed from: f */
    public final /* synthetic */ w f280474f;

    /* renamed from: g */
    public final /* synthetic */ AudioDeviceInfo f280475g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, AudioDeviceInfo audioDeviceInfo, Continuation continuation) {
        super(2, continuation);
        this.f280474f = wVar;
        this.f280475g = audioDeviceInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(this.f280474f, this.f280475g, continuation);
        sVar.f280473e = obj;
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0062 A[Catch: CancellationException -> 0x01d8, TryCatch #0 {CancellationException -> 0x01d8, blocks: (B:113:0x001c, B:128:0x0056, B:129:0x005c, B:131:0x0062, B:133:0x0066, B:135:0x006d, B:137:0x0078, B:139:0x0084, B:141:0x008f, B:143:0x00a6, B:146:0x00b0, B:163:0x00d0, B:165:0x00dc, B:167:0x00e2, B:173:0x00ed, B:175:0x00ff, B:177:0x011f, B:178:0x012c, B:180:0x0130, B:183:0x0138, B:174:0x00f2, B:184:0x013f, B:186:0x014d, B:188:0x0153, B:194:0x015e, B:196:0x0170, B:198:0x0185, B:195:0x0163, B:199:0x0197, B:201:0x019b, B:202:0x01b1, B:204:0x01b5, B:205:0x01cf, B:118:0x002f, B:120:0x0035, B:122:0x0039, B:124:0x0043), top: B:213:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0066 A[Catch: CancellationException -> 0x01d8, TryCatch #0 {CancellationException -> 0x01d8, blocks: (B:113:0x001c, B:128:0x0056, B:129:0x005c, B:131:0x0062, B:133:0x0066, B:135:0x006d, B:137:0x0078, B:139:0x0084, B:141:0x008f, B:143:0x00a6, B:146:0x00b0, B:163:0x00d0, B:165:0x00dc, B:167:0x00e2, B:173:0x00ed, B:175:0x00ff, B:177:0x011f, B:178:0x012c, B:180:0x0130, B:183:0x0138, B:174:0x00f2, B:184:0x013f, B:186:0x014d, B:188:0x0153, B:194:0x015e, B:196:0x0170, B:198:0x0185, B:195:0x0163, B:199:0x0197, B:201:0x019b, B:202:0x01b1, B:204:0x01b5, B:205:0x01cf, B:118:0x002f, B:120:0x0035, B:122:0x0039, B:124:0x0043), top: B:213:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x011f A[Catch: CancellationException -> 0x01d8, TryCatch #0 {CancellationException -> 0x01d8, blocks: (B:113:0x001c, B:128:0x0056, B:129:0x005c, B:131:0x0062, B:133:0x0066, B:135:0x006d, B:137:0x0078, B:139:0x0084, B:141:0x008f, B:143:0x00a6, B:146:0x00b0, B:163:0x00d0, B:165:0x00dc, B:167:0x00e2, B:173:0x00ed, B:175:0x00ff, B:177:0x011f, B:178:0x012c, B:180:0x0130, B:183:0x0138, B:174:0x00f2, B:184:0x013f, B:186:0x014d, B:188:0x0153, B:194:0x015e, B:196:0x0170, B:198:0x0185, B:195:0x0163, B:199:0x0197, B:201:0x019b, B:202:0x01b1, B:204:0x01b5, B:205:0x01cf, B:118:0x002f, B:120:0x0035, B:122:0x0039, B:124:0x0043), top: B:213:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0130 A[Catch: CancellationException -> 0x01d8, TryCatch #0 {CancellationException -> 0x01d8, blocks: (B:113:0x001c, B:128:0x0056, B:129:0x005c, B:131:0x0062, B:133:0x0066, B:135:0x006d, B:137:0x0078, B:139:0x0084, B:141:0x008f, B:143:0x00a6, B:146:0x00b0, B:163:0x00d0, B:165:0x00dc, B:167:0x00e2, B:173:0x00ed, B:175:0x00ff, B:177:0x011f, B:178:0x012c, B:180:0x0130, B:183:0x0138, B:174:0x00f2, B:184:0x013f, B:186:0x014d, B:188:0x0153, B:194:0x015e, B:196:0x0170, B:198:0x0185, B:195:0x0163, B:199:0x0197, B:201:0x019b, B:202:0x01b1, B:204:0x01b5, B:205:0x01cf, B:118:0x002f, B:120:0x0035, B:122:0x0039, B:124:0x0043), top: B:213:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x014d A[Catch: CancellationException -> 0x01d8, TryCatch #0 {CancellationException -> 0x01d8, blocks: (B:113:0x001c, B:128:0x0056, B:129:0x005c, B:131:0x0062, B:133:0x0066, B:135:0x006d, B:137:0x0078, B:139:0x0084, B:141:0x008f, B:143:0x00a6, B:146:0x00b0, B:163:0x00d0, B:165:0x00dc, B:167:0x00e2, B:173:0x00ed, B:175:0x00ff, B:177:0x011f, B:178:0x012c, B:180:0x0130, B:183:0x0138, B:174:0x00f2, B:184:0x013f, B:186:0x014d, B:188:0x0153, B:194:0x015e, B:196:0x0170, B:198:0x0185, B:195:0x0163, B:199:0x0197, B:201:0x019b, B:202:0x01b1, B:204:0x01b5, B:205:0x01cf, B:118:0x002f, B:120:0x0035, B:122:0x0039, B:124:0x0043), top: B:213:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0163 A[Catch: CancellationException -> 0x01d8, TryCatch #0 {CancellationException -> 0x01d8, blocks: (B:113:0x001c, B:128:0x0056, B:129:0x005c, B:131:0x0062, B:133:0x0066, B:135:0x006d, B:137:0x0078, B:139:0x0084, B:141:0x008f, B:143:0x00a6, B:146:0x00b0, B:163:0x00d0, B:165:0x00dc, B:167:0x00e2, B:173:0x00ed, B:175:0x00ff, B:177:0x011f, B:178:0x012c, B:180:0x0130, B:183:0x0138, B:174:0x00f2, B:184:0x013f, B:186:0x014d, B:188:0x0153, B:194:0x015e, B:196:0x0170, B:198:0x0185, B:195:0x0163, B:199:0x0197, B:201:0x019b, B:202:0x01b1, B:204:0x01b5, B:205:0x01cf, B:118:0x002f, B:120:0x0035, B:122:0x0039, B:124:0x0043), top: B:213:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0185 A[Catch: CancellationException -> 0x01d8, TryCatch #0 {CancellationException -> 0x01d8, blocks: (B:113:0x001c, B:128:0x0056, B:129:0x005c, B:131:0x0062, B:133:0x0066, B:135:0x006d, B:137:0x0078, B:139:0x0084, B:141:0x008f, B:143:0x00a6, B:146:0x00b0, B:163:0x00d0, B:165:0x00dc, B:167:0x00e2, B:173:0x00ed, B:175:0x00ff, B:177:0x011f, B:178:0x012c, B:180:0x0130, B:183:0x0138, B:174:0x00f2, B:184:0x013f, B:186:0x014d, B:188:0x0153, B:194:0x015e, B:196:0x0170, B:198:0x0185, B:195:0x0163, B:199:0x0197, B:201:0x019b, B:202:0x01b1, B:204:0x01b5, B:205:0x01cf, B:118:0x002f, B:120:0x0035, B:122:0x0039, B:124:0x0043), top: B:213:0x0014 }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
