package com.tencent.mm.plugin.dbbackup;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes10.dex */
public class b implements so4.a {

    /* renamed from: c */
    public static final String[] f91436c = {StateEvent.Name.MESSAGE, "ImgInfo2", "videoinfo2", "EmojiInfo", "rconversation", "appattach"};

    /* renamed from: a */
    public final e0 f91437a;

    /* renamed from: b */
    public q3 f91438b = null;

    public b(e0 e0Var) {
        this.f91437a = e0Var;
    }

    public static /* synthetic */ void b(r3 r3Var, Context context, boolean z16) {
        r3Var.dismiss();
        Toast.makeText(context, "Database scan ".concat(z16 ? "succeeded" : StateEvent.ProcessResult.FAILED), 0).show();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:475:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x0a12  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x0a18  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x0a1d  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x092b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:816:0x08b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:820:0x0933 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:835:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:843:? A[RETURN, SYNTHETIC] */
    @Override // so4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(final android.content.Context r46, java.lang.String[] r47, java.lang.String r48) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.dbbackup.b.a(android.content.Context, java.lang.String[], java.lang.String):boolean");
    }
}
