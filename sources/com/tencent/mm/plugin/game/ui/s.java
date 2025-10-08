package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Looper;
import android.widget.Button;
import android.widget.ProgressBar;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class s {

    /* renamed from: a */
    public final Context f133286a;

    /* renamed from: b */
    public r0 f133287b = null;

    /* renamed from: c */
    public n6 f133288c = null;

    /* renamed from: d */
    public n5 f133289d = null;

    /* renamed from: e */
    public m6 f133290e = null;

    /* renamed from: f */
    public DialogInterface.OnClickListener f133291f = null;

    /* renamed from: g */
    public int f133292g = 0;

    /* renamed from: h */
    public String f133293h = null;

    /* renamed from: i */
    public final com.tencent.mm.sdk.platformtools.e4 f133294i = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new r(this), false);

    public s(Context context) {
        this.f133286a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.plugin.game.model.b r14, com.tencent.mm.plugin.game.model.c0 r15) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.s.a(com.tencent.mm.plugin.game.model.b, com.tencent.mm.plugin.game.model.c0):void");
    }

    public void b(ProgressBar progressBar, Button button, com.tencent.mm.plugin.game.model.b bVar, com.tencent.mm.plugin.game.model.c0 c0Var) {
        if (progressBar == null || button == null) {
            return;
        }
        button.setEnabled(true);
        button.setVisibility(0);
        if (bVar.Z1 == 1) {
            if (!bVar.f131778g2) {
                button.setText(R.string.fk9);
                button.setVisibility(0);
                progressBar.setVisibility(8);
                return;
            } else {
                button.setEnabled(false);
                button.setText(R.string.fk_);
                button.setVisibility(0);
                progressBar.setVisibility(8);
                return;
            }
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        if (com.tencent.mm.pluginsdk.model.app.w.p(this.f133286a, bVar)) {
            int iJ = aw2.f.j(bVar.field_packageName);
            if (bVar.f131782k2 <= iJ) {
                button.setVisibility(0);
                progressBar.setVisibility(8);
                if (bVar.f131779h2 == 12) {
                    button.setText(R.string.flu);
                } else {
                    button.setText(R.string.fnb);
                }
            } else if (c0Var.f131813b == 1) {
                progressBar.setVisibility(0);
                progressBar.setProgress(c0Var.f131815d);
                button.setVisibility(8);
            } else {
                if (bVar.f131779h2 == 12) {
                    button.setText(R.string.flw);
                } else {
                    button.setText(R.string.fkb);
                }
                button.setVisibility(0);
                progressBar.setVisibility(8);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameActionBtnHandler", "AppId: %s installed, local: %d, server: %d", bVar.field_appId, Integer.valueOf(iJ), Integer.valueOf(bVar.f131782k2));
            return;
        }
        if (bVar.P0()) {
            button.setVisibility(0);
            progressBar.setVisibility(8);
            if (bVar.f131779h2 == 12) {
                button.setText(R.string.flu);
                return;
            } else {
                button.setText(R.string.fnb);
                return;
            }
        }
        int i16 = bVar.Z1;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 == 2) {
                    button.setText(R.string.fk8);
                    button.setVisibility(0);
                    progressBar.setVisibility(8);
                } else if (i16 != 3) {
                    if (i16 != 4) {
                        button.setVisibility(8);
                        progressBar.setVisibility(8);
                    } else {
                        button.setText(R.string.fka);
                        button.setVisibility(0);
                        progressBar.setVisibility(8);
                    }
                } else {
                    if (c0Var == null) {
                        button.setText(R.string.fk7);
                        button.setVisibility(0);
                        progressBar.setVisibility(8);
                        return;
                    }
                    int i17 = c0Var.f131813b;
                    if (i17 == 0) {
                        button.setText(R.string.fk7);
                        button.setVisibility(0);
                        progressBar.setVisibility(8);
                    } else if (i17 == 1) {
                        int i18 = c0Var.f131814c;
                        if (i18 == 3) {
                            button.setText(R.string.fn_);
                        } else if (i18 == 1) {
                            progressBar.setProgress(c0Var.f131815d);
                            button.setVisibility(8);
                            progressBar.setVisibility(0);
                        }
                    } else if (i17 == 2) {
                        if (bVar.f131779h2 == 12) {
                            button.setText(R.string.fm0);
                        } else {
                            button.setText(R.string.fn9);
                        }
                        button.setVisibility(0);
                        progressBar.setVisibility(8);
                    } else if (i17 == 3) {
                        if (bVar.f131779h2 == 12) {
                            button.setText(R.string.fn6);
                        } else {
                            button.setText(R.string.fn5);
                        }
                        button.setVisibility(0);
                        progressBar.setVisibility(8);
                    }
                }
            } else if (bVar.f131778g2) {
                button.setEnabled(false);
                button.setText(R.string.fk_);
                button.setVisibility(0);
                progressBar.setVisibility(8);
            } else {
                button.setText(R.string.fk9);
                button.setVisibility(0);
                progressBar.setVisibility(8);
            }
        } else {
            if (c0Var == null) {
                button.setVisibility(8);
                progressBar.setVisibility(8);
                return;
            }
            int i19 = c0Var.f131813b;
            if (i19 == 0) {
                if (bVar.f131779h2 == 12) {
                    button.setText(R.string.fn8);
                } else {
                    button.setText(R.string.fn7);
                }
                button.setVisibility(0);
                progressBar.setVisibility(8);
            } else if (i19 == 1) {
                int i26 = c0Var.f131814c;
                if (i26 == 3) {
                    button.setText(R.string.fn_);
                    button.setVisibility(0);
                    progressBar.setVisibility(8);
                } else if (i26 == 1) {
                    progressBar.setProgress(c0Var.f131815d);
                    button.setVisibility(8);
                    progressBar.setVisibility(0);
                }
            } else if (i19 == 2) {
                if (bVar.f131779h2 == 12) {
                    button.setText(R.string.fm0);
                } else {
                    button.setText(R.string.fn9);
                }
                button.setVisibility(0);
                progressBar.setVisibility(8);
            } else if (i19 == 3) {
                if (bVar.f131779h2 == 12) {
                    button.setText(R.string.fn6);
                } else {
                    button.setText(R.string.fn5);
                }
                button.setVisibility(0);
                progressBar.setVisibility(8);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameActionBtnHandler", "updateBtnStateAndText: %s, Status: %d, Text: %s", bVar.field_appId, Integer.valueOf(bVar.Z1), button.getText());
    }
}
