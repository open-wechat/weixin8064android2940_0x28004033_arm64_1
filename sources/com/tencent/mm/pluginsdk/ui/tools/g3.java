package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import wq4.ao0;
import wq4.r30;

/* loaded from: classes6.dex */
public class g3 extends b93.v {
    public static final g3 C = new g3();
    public int A;
    public boolean B;

    /* renamed from: x, reason: collision with root package name */
    public String f181195x;

    /* renamed from: y, reason: collision with root package name */
    public String f181196y;

    /* renamed from: z, reason: collision with root package name */
    public String f181197z;

    public g3() {
        super(null);
        this.f181195x = "";
        this.f181196y = "";
        this.f181197z = "";
        this.A = 0;
        this.B = false;
    }

    public static String c0(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf(47) + 1;
            if (iLastIndexOf < 0 || iLastIndexOf == str.length()) {
                iLastIndexOf = 0;
            }
            return str.substring(iLastIndexOf, str.length());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilesFloatBall.FilesMultiTaskHelper", "get file name error " + e16.getMessage(), null);
            return " ";
        }
    }

    @Override // b93.v, b93.b
    public void C(boolean z16, int i16) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesMultiTaskHelper", "onMenuFloatBallSelected, enter float ball", null);
            l(null, true);
            com.tencent.mm.sdk.platformtools.z5.b(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f49404l73);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document.receiver");
            intent.setPackage("com.tencent.mtt");
            intent.putExtra("key_reader_sdk_window_close", true);
            try {
                context.sendBroadcast(intent);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilesFloatBall.FilesMultiTaskHelper", "closeQb() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) {
        return super.U(i16, this.B);
    }

    public void d0(String str, String str2, String str3, int i16, r30 r30Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesMultiTaskHelper", "onCreate, filePath:%s fileExt:%s fileName:%s sence:%s", str, str2, str3, Integer.valueOf(i16));
        y(4, com.tencent.mm.plugin.multitask.s0.c(str));
        this.f181195x = str;
        this.f181196y = str2;
        this.f181197z = str3;
        if (TextUtils.isEmpty(str3)) {
            this.f181197z = c0(str);
        }
        this.B = false;
        this.A = i16;
        b0(r30Var);
        ao0 ao0Var = new ao0();
        ao0Var.set(0, Boolean.FALSE);
        ao0Var.set(1, str);
        ao0Var.set(2, str2);
        ao0Var.set(7, Long.valueOf(com.tencent.mm.vfs.w6.l(str)));
        ao0Var.set(5, Integer.valueOf(Integer.valueOf(i16).intValue()));
        try {
            this.f13397a.field_data = ao0Var.toByteArray();
            J();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FilesFloatBall.FilesMultiTaskHelper", e16, "", new Object[0]);
        }
        this.f13397a.E0().set(4, this.f181196y);
        this.f13397a.E0().set(1, this.f181197z);
        J();
    }

    @Override // b93.b
    public long n() {
        return 1500L;
    }

    @Override // b93.b
    public boolean x() {
        return false;
    }
}
