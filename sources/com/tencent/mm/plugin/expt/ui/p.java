package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptDebugUI f94308d;

    public p(ExptDebugUI exptDebugUI) {
        this.f94308d = exptDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        OutputStream outputStreamL;
        ExptDebugUI exptDebugUI;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptDebugUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayListGa = oy1.e.Hb().ga();
        String str = vj0.b.D() + "expt_export_" + x8.i1() + ".txt";
        if (w6.k(str)) {
            w6.h(str);
        }
        OutputStream outputStream = null;
        if (w6.e(str)) {
            try {
                outputStreamL = w6.L(str, false);
                try {
                    Iterator it = arrayListGa.iterator();
                    while (it.hasNext()) {
                        outputStreamL.write((((Integer) it.next()).intValue() + APLogFileUtil.SEPARATOR_LINE).getBytes());
                    }
                    outputStreamL.flush();
                } catch (Exception unused) {
                    if (outputStreamL != null) {
                        outputStreamL.close();
                    }
                    exptDebugUI = this.f94308d;
                    exptDebugUI.f.setText("Success export expt exptid : " + str);
                    com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, "expt_id", str, null);
                    co.a.makeText(exptDebugUI.getContext(), exptDebugUI.getContext().getString(R.string.f46332st) + ":" + str, 0).show();
                    ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptDebugUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                } catch (Throwable th6) {
                    th = th6;
                    outputStream = outputStreamL;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                outputStreamL = null;
            } catch (Throwable th7) {
                th = th7;
            }
            try {
                outputStreamL.close();
            } catch (IOException unused4) {
            }
        }
        exptDebugUI = this.f94308d;
        exptDebugUI.f.setText("Success export expt exptid : " + str);
        try {
            com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, "expt_id", str, null);
            co.a.makeText(exptDebugUI.getContext(), exptDebugUI.getContext().getString(R.string.f46332st) + ":" + str, 0).show();
        } catch (Exception unused5) {
            co.a.makeText(exptDebugUI.getContext(), "copy failure", 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptDebugUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
