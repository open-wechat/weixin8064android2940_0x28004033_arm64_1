package ib0;

import android.content.Intent;
import android.os.SystemClock;
import bv4.w;
import com.tencent.mm.plugin.vlog.model.b0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.File;
import jb0.u;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes10.dex */
public class m extends w implements u {
    public void aa(String path, float f16, boolean z16) {
        b0 b0Var = b0.f165476a;
        kotlin.jvm.internal.o.g(path, "path");
        m2.j("MicroMsg.FinderVideoShell", "markRemuxFinish, qualityScore:" + f16 + ", path:" + path + ", isLongVideo:" + z16, null);
        if (z16) {
            boolean z17 = x8.f182599a;
            b0.f165488m = SystemClock.elapsedRealtime();
        } else {
            boolean z18 = x8.f182599a;
            b0.f165487l = SystemClock.elapsedRealtime();
        }
        String str = b0.f165477b;
        if (z16) {
            str = str + "_long";
        }
        w6.c(path, str);
        b0.f165492q = f16;
    }

    public void da(boolean z16) {
        b0 b0Var = b0.f165476a;
        m2.j("MicroMsg.FinderVideoShell", "markStartRemux, isLongVideo:" + z16, null);
        if (z16) {
            boolean z17 = x8.f182599a;
            b0.f165490o = SystemClock.elapsedRealtime();
        } else {
            boolean z18 = x8.f182599a;
            b0.f165489n = SystemClock.elapsedRealtime();
        }
    }

    public void fa() {
        b0 b0Var = b0.f165476a;
        if (!b0Var.a()) {
            b0Var.b();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        long j16 = b0.f165482g;
        long j17 = 0;
        jSONObject2.put("stage_1", j16 > 0 ? j16 - b0.f165481f : 0L);
        jSONObject2.put("stage_2", b0.f165483h - b0.f165481f);
        long j18 = b0.f165485j;
        if (j18 > 0) {
            long j19 = b0.f165484i;
            if (j19 > 0) {
                j17 = j18 - j19;
            }
        }
        jSONObject2.put("stage_3", j17);
        jSONObject2.put("stage_4", b0.f165487l - b0.f165489n);
        jSONObject2.put("stage_5", b0.f165488m - b0.f165490o);
        jSONObject2.put("stage_6", b0.f165491p);
        jSONObject.put("time_cost", jSONObject2);
        jSONObject.put("quality_score", Float.valueOf(b0.f165492q));
        m2.j("MicroMsg.FinderVideoShell", "reportVideoResult:" + jSONObject + ", path:" + b0.f165478c, null);
        boolean z16 = true;
        if (b0.f165478c.length() > 0) {
            w6.v(new File(b0.f165478c).getParentFile().getAbsolutePath());
            String str = b0.f165478c;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            w6.T(str, bytes, 0, bytes.length);
        } else {
            z16 = false;
        }
        Intent intent = new Intent("wechat.shell.FINDER_VIDEO_TEST_FINISH");
        intent.putExtra(oa.b.SUCCESS, z16);
        a3.f181960a.sendBroadcast(intent);
    }
}
