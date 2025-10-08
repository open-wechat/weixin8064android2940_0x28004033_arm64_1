package ly4;

import android.content.Intent;
import android.os.Bundle;
import b93.v;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.s0;
import com.tencent.mm.pluginsdk.ui.tools.g3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.util.HashSet;
import wq4.ao0;

/* loaded from: classes6.dex */
public class b extends v implements c {
    public static boolean A;
    public static long B;

    /* renamed from: x */
    public final ao0 f301418x;

    /* renamed from: y */
    public boolean f301419y;

    /* renamed from: z */
    public boolean f301420z;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("app_type");
        hashSet.add("app_media_id");
        hashSet.add("app_msg_id");
        hashSet.add("app_show_share");
        hashSet.add(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        hashSet.add("msg_talker");
        A = false;
        B = 0L;
    }

    public b(s83.c cVar) {
        super(cVar);
        this.f301418x = new ao0();
        this.f301419y = false;
        this.f301420z = false;
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) {
        return super.U(i16, this.f301419y);
    }

    @Override // b93.b, b93.e
    public boolean c(int i16) {
        ao0 ao0Var = this.f301418x;
        if ((x8.K0(ao0Var.getString(1)) || w6.k(ao0Var.getString(1))) && !this.f301420z) {
            return !(this instanceof g3);
        }
        return false;
    }

    public void c0(String str, String str2, int i16, boolean z16) {
        Bundle extras;
        m2.j("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", "onCreate, filePath:%s fileExt:%s sence:%s", str, str2, Integer.valueOf(i16));
        y(4, s0.c(str));
        this.f301419y = false;
        ao0 ao0Var = this.f301418x;
        ao0Var.set(1, str);
        ao0Var.set(7, Long.valueOf(w6.l(str)));
        if (!z16) {
            ao0Var.set(2, str2);
            ao0Var.set(5, Integer.valueOf(i16));
            ao0Var.set(0, Boolean.FALSE);
            try {
                this.f13397a.field_data = ao0Var.toByteArray();
            } catch (IOException e16) {
                m2.e("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", "handleMultiTaskInfoClicked", e16);
            }
            J();
            return;
        }
        s83.c cVar = this.f13431d;
        if (cVar.getIntent() != null) {
            Intent intent = cVar.getIntent();
            if (ao0Var != null && (extras = intent.getExtras()) != null) {
                ao0Var.set(8, extras.getString("app_type"));
                ao0Var.set(9, extras.getString("app_media_id"));
                ao0Var.set(10, Long.valueOf(extras.getLong("app_msg_id")));
                ao0Var.set(11, Boolean.valueOf(extras.getBoolean("app_show_share")));
                ao0Var.set(12, Integer.valueOf(extras.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)));
                ao0Var.set(30, extras.getString("msg_talker"));
            }
            ao0Var.set(0, Boolean.TRUE);
            try {
                this.f13397a.field_data = ao0Var.toByteArray();
            } catch (IOException e17) {
                m2.e("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", "handleMultiTaskInfoClicked", e17);
            }
            J();
        }
    }

    public void d0(String str, String str2) {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        multiTaskInfo.E0().set(1, str2);
        multiTaskInfo.E0().set(4, str);
        J();
    }

    public void e0(long j16) {
        ao0 ao0Var = this.f301418x;
        if (ao0Var != null) {
            ao0Var.set(7, Long.valueOf(j16));
            try {
                this.f13397a.field_data = ao0Var.toByteArray();
            } catch (IOException e16) {
                m2.e("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", "updateFileLen", e16);
            }
        }
    }

    @Override // b93.b
    public long n() {
        return 1000L;
    }

    @Override // b93.b
    public boolean u() {
        return !this.f301420z;
    }

    @Override // b93.b
    public boolean x() {
        ao0 ao0Var = this.f301418x;
        return (x8.K0(ao0Var.getString(1)) || w6.k(ao0Var.getString(1))) && !this.f301420z;
    }
}
