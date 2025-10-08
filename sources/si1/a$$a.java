package si1;

import android.content.Context;
import android.view.MenuItem;
import ch.w;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.matrix.batterycanary.stats.k;
import com.tencent.mm.plugin.battery.stats.MMBatteryStatsActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.xa;
import dh.t0;
import java.util.Collections;
import tw4.g4;
import tw4.o4;
import tw4.t4;
import wg.a;

/* loaded from: classes11.dex */
public final /* synthetic */ class a$$a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMBatteryStatsActivity f356504d;

    public /* synthetic */ a$$a(MMBatteryStatsActivity mMBatteryStatsActivity) {
        this.f356504d = mMBatteryStatsActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = MMBatteryStatsActivity.f88408n;
        final MMBatteryStatsActivity mMBatteryStatsActivity = this.f356504d;
        mMBatteryStatsActivity.getClass();
        a.b(k.class, new t0() { // from class: si1.a$$f
            @Override // dh.t0
            public final void accept(Object obj) {
                final k kVar = (k) obj;
                int i17 = MMBatteryStatsActivity.f88408n;
                final MMBatteryStatsActivity mMBatteryStatsActivity2 = mMBatteryStatsActivity;
                mMBatteryStatsActivity2.getClass();
                i1 i1Var = new i1((Context) mMBatteryStatsActivity2.getContext(), 1, true);
                i1Var.f198461i = new o4() { // from class: si1.a$$g
                    @Override // tw4.o4
                    public final void onCreateMMMenu(g4 g4Var) {
                        int i18 = MMBatteryStatsActivity.f88408n;
                        g4Var.add(":main");
                        kVar.getClass();
                        for (String str : Collections.emptySet()) {
                            if (!FlattProperty.PROC_MM.equals(str)) {
                                g4Var.add(":" + str);
                            }
                        }
                    }
                };
                i1Var.f198469q = new t4() { // from class: si1.a$$h
                    @Override // tw4.t4
                    public final void onMMMenuItemSelected(MenuItem menuItem2, int i18) {
                        int i19 = MMBatteryStatsActivity.f88408n;
                        MMBatteryStatsActivity mMBatteryStatsActivity3 = mMBatteryStatsActivity2;
                        mMBatteryStatsActivity3.getClass();
                        String string = menuItem2.getTitle().toString();
                        if (string.contains(":")) {
                            String strSubstring = string.substring(string.lastIndexOf(":") + 1);
                            mMBatteryStatsActivity3.removeAllOptionMenu();
                            mMBatteryStatsActivity3.addTextOptionMenu(1, ":" + strSubstring, new a$$a(mMBatteryStatsActivity3), null, xa.NORMAL);
                            e eVar = mMBatteryStatsActivity3.f88409e;
                            eVar.f23770e = strSubstring;
                            eVar.f23769d = 0;
                            eVar.f23768c.post(new w(eVar));
                            mMBatteryStatsActivity3.f88409e.b();
                            mMBatteryStatsActivity3.L6(0);
                        }
                    }
                };
                i1Var.s(true);
                i1Var.q("\u9009\u62e9\u8fdb\u7a0b", 17, 0);
                i1Var.e(true);
                i1Var.u();
            }
        });
        return false;
    }
}
