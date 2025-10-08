package d80;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes10.dex */
public final class z1 extends e0.b {

    /* renamed from: a */
    public final int f208939a;

    public z1(int i16) {
        this.f208939a = i16;
    }

    @Override // e0.b
    public Intent a(Context context, Object obj) {
        RecordConfigProvider input = (RecordConfigProvider) obj;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(input, "input");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaOptService", "createIntent", null);
        int i16 = MMRecordUI.f146413s;
        Intent intent = new Intent(context, (Class<?>) MMRecordUI.class);
        intent.putExtra("KEY_PARAMS_CONFIG", input);
        intent.putExtra("KEY_PARAMS_EXIT_ANIM", R.anim.e1);
        intent.putExtra("KEY_PARAMS_TO_WHERE", this.f208939a);
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0093  */
    @Override // e0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(int r26, android.content.Intent r27) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d80.z1.c(int, android.content.Intent):java.lang.Object");
    }
}
