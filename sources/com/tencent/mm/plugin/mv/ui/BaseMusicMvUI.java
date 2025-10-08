package com.tencent.mm.plugin.mv.ui;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvSongControlUIC;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Set;
import kotlin.Metadata;
import ph5.o1;
import ph5.q1;
import wq4.vh4;
import y80.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/BaseMusicMvUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class BaseMusicMvUI extends MMSecDataActivity {

    /* renamed from: e */
    public final String f142043e = "MicroMsg.Mv.BaseMusicMvUI";

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, o1.a(MusicMvSongControlUIC.class));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        vh4 vh4Var;
        super.onCreate(bundle);
        ((e) ((z80.e) n0.c(z80.e.class))).Ca(this, new qo3.e(vh4.class, 7, true));
        vh4 vh4Var2 = (vh4) ((e) ((z80.e) n0.c(z80.e.class))).ya(this, 7, vh4.class);
        String str = this.f142043e;
        if (vh4Var2 != null && (vh4Var = (vh4) ((e) ((z80.e) n0.c(z80.e.class))).ma(this, 1, 7, vh4.class)) != null) {
            vh4Var2.f412524d = vh4Var.f412524d;
            vh4Var2.f412525e = vh4Var.f412525e;
            vh4Var2.f412526f = vh4Var.f412526f;
            vh4Var2.f412527g = vh4Var.f412527g;
            vh4Var2.f412529i = vh4Var.f412529i;
            m2.j(str, "init mv page scene:" + vh4Var.f412524d + " contextId:" + vh4Var.f412525e + " finderCommentScene:" + vh4Var.f412526f + " finderContextId:" + vh4Var.f412529i, null);
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_mv_report_data");
        if (byteArrayExtra != null) {
            try {
                vh4 vh4Var3 = new vh4();
                vh4Var3.parseFrom(byteArrayExtra);
                vh4 vh4Var4 = (vh4) ((e) ((z80.e) n0.c(z80.e.class))).ya(this, 7, vh4.class);
                if (vh4Var4 != null) {
                    vh4Var4.f412524d = vh4Var3.f412524d;
                    vh4Var4.f412525e = vh4Var3.f412525e;
                    vh4Var4.f412526f = vh4Var3.f412526f;
                    vh4Var4.f412527g = vh4Var4.f412527g;
                    m2.j(str, "init mv page report data from intent, " + vh4Var3.f412524d + ' ' + vh4Var3.f412525e + ' ' + vh4Var3.f412526f, null);
                }
            } catch (Exception e16) {
                m2.n(str, e16, e16.getMessage(), new Object[0]);
            }
        }
    }
}
