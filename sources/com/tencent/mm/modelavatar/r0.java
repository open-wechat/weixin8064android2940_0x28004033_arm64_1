package com.tencent.mm.modelavatar;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.d4;
import java.util.List;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class r0 extends ht4.q0 implements rt.j0 {

    /* renamed from: f */
    public static final String[] f66428f = {"CREATE TABLE IF NOT EXISTS img_flag ( username VARCHAR(40) PRIMARY KEY , imgflag int , lastupdatetime int , reserved1 text ,reserved2 text ,reserved3 int ,reserved4 int ,updateflag int default 0)", "alter table img_flag add updateflag int default 0;", "CREATE INDEX IF NOT EXISTS img_flag_small_url_index ON img_flag ( reserved2 )"};

    /* renamed from: d */
    public final xu4.a0 f66429d;

    /* renamed from: e */
    public final rj.j f66430e = new mn0.i(800);

    public r0(xu4.a0 a0Var) {
        this.f66429d = a0Var;
    }

    public boolean e0(List list) {
        boolean z16 = false;
        if (list != null && list.size() != 0) {
            long id6 = Thread.currentThread().getId();
            xu4.a0 a0Var = this.f66429d;
            long jB = a0Var.b(id6);
            for (int i16 = 0; i16 < list.size(); i16++) {
                try {
                    x0((q0) list.get(i16));
                } catch (Exception e16) {
                    m2.e("MicroMsg.ImgFlagStorage", "" + e16.getMessage(), null);
                }
            }
            z16 = true;
            a0Var.h(jB);
        }
        return z16;
    }

    public q0 q0(String str) {
        rj.j jVar = this.f66430e;
        q0 q0Var = (q0) ((on0.f) jVar).i(str);
        if (q0Var != null && q0Var.e().equals(str)) {
            return q0Var;
        }
        StringBuilder sb6 = new StringBuilder("select img_flag.username,img_flag.imgflag,img_flag.lastupdatetime,img_flag.reserved1,img_flag.reserved2,img_flag.reserved3,img_flag.reserved4,img_flag.updateflag from img_flag where img_flag.username=\"");
        x8.n(str);
        sb6.append(str);
        sb6.append("\"");
        q0 q0Var2 = null;
        Cursor cursorA = this.f66429d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            q0Var2 = new q0();
            q0Var2.a(cursorA);
        }
        cursorA.close();
        ((on0.f) jVar).j(str, q0Var2);
        return q0Var2;
    }

    public final boolean s0(q0 q0Var) {
        boolean z16;
        m2.j("MicroMsg.ImgFlagStorage", "username = %s, new smallImageUrl = %s, bigImageUrl = %s", q0Var.e(), q0Var.d(), q0Var.c());
        q0 q0VarQ0 = q0(q0Var.e());
        xu4.a0 a0Var = this.f66429d;
        rj.j jVar = this.f66430e;
        if (q0VarQ0 == null) {
            ((on0.f) jVar).j(q0Var.e(), q0Var);
            nh5.a.g(null, q0Var.e() != null);
            q0Var.f66412c = (int) (System.currentTimeMillis() / 1000);
            q0Var.f();
            q0Var.f66418i = -1;
            z16 = ((int) a0Var.y("img_flag", d4.COL_USERNAME, q0Var.b(), false)) > -1;
            if (z16) {
                doNotify(q0Var.e(), 2, q0Var.e());
            }
            return z16;
        }
        m2.j("MicroMsg.ImgFlagStorage", "old, smallImageUrl = %s, bigImageUrl = %s", q0VarQ0.d(), q0VarQ0.c());
        ((on0.f) jVar).remove(q0Var.e());
        ((wf1.p) ((rt.b0) bv4.n0.c(rt.b0.class))).Ka(q0Var.e(), null);
        nh5.a.g(null, q0Var.e() != null);
        q0Var.f66412c = (int) (System.currentTimeMillis() / 1000);
        q0Var.f66418i |= 4;
        ContentValues contentValuesB = q0Var.b();
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(q0Var.e());
        z16 = a0Var.e("img_flag", contentValuesB, "username=?", new String[]{sb6.toString()}) > 0;
        if (z16) {
            doNotify(q0Var.e(), 3, q0Var.e());
        }
        return z16;
    }

    public void t0(String str) {
        if (x8.K0(str)) {
            return;
        }
        ((on0.f) this.f66430e).remove(str);
        this.f66429d.delete("img_flag", "username=?", new String[]{"" + str});
    }

    public boolean x0(q0 q0Var) {
        String strE = q0Var.e();
        if (d3.u4(strE)) {
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strE, true);
            if (d3VarN != null && !x8.K0(d3VarN.h1()) && !d3VarN.h1().equals(strE)) {
                m2.j("MicroMsg.ImgFlagStorage", "recursive clear avatar cache username: %s, imgFlag.Username: %s", d3VarN.h1(), strE);
                q0 q0Var2 = new q0();
                q0Var2.f66410a = d3VarN.h1();
                q0Var2.f66414e = q0Var.c();
                q0Var2.f66413d = q0Var.d();
                q0Var2.f66418i = q0Var.f66418i;
                q0Var2.f66411b = q0Var.f66411b;
                q0Var2.f66415f = q0Var.f66415f == 0 ? 0 : 1;
                s0(q0Var2);
            }
        }
        return s0(q0Var);
    }
}
