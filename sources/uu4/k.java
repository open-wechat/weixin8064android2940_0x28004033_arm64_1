package uu4;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import wq4.cv3;
import wq4.mf4;

/* loaded from: classes9.dex */
public class k extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f376132f = {l0.getCreateSQLs(j.f376131z, "EmojiInfoDesc")};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f376133g = {"create index if not exists descGroupIdIndex on EmojiInfoDesc ( groupId )", "create index if not exists descMd5Index on EmojiInfoDesc ( md5 )"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376134d;

    /* renamed from: e, reason: collision with root package name */
    public final SharedPreferences f376135e;

    public k(i0 i0Var) {
        super(i0Var, j.f376131z, "EmojiInfoDesc", f376133g);
        this.f376134d = i0Var;
        this.f376135e = PreferenceManager.getDefaultSharedPreferences(a3.f181960a);
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        j jVar = (j) f0Var;
        if (jVar == null) {
            return false;
        }
        String str = jVar.field_md5;
        if (str == null) {
            str = "";
        }
        if (!(str.length() == 32)) {
            return false;
        }
        jVar.field_md5_lang = jVar.field_md5 + jVar.field_lang;
        long jD = this.f376134d.d("EmojiInfoDesc", "md5_lang", jVar.convertTo());
        if (jD != -1) {
            String str2 = jVar.field_md5;
            doNotify(str2 != null ? str2 : "");
        }
        return jD >= 0;
    }

    public void x0(mf4 mf4Var, String str, String str2) {
        if (mf4Var.f404879d == null) {
            m2.s("MicroMsg.emoji.EmojiInfoDescStorage", "msg desc list is null", null);
            return;
        }
        j jVar = new j();
        jVar.field_groupId = str;
        jVar.field_md5 = str2;
        Iterator it = mf4Var.f404879d.iterator();
        while (it.hasNext()) {
            cv3 cv3Var = (cv3) it.next();
            jVar.field_desc = cv3Var.f396827e;
            jVar.field_lang = cv3Var.f396826d;
            jVar.field_md5_lang = jVar.field_md5 + jVar.field_lang;
            this.f376134d.d("EmojiInfoDesc", "md5_lang", jVar.convertTo());
        }
    }
}
