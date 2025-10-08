package l0;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* loaded from: classes12.dex */
public class s implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, f0 {

    /* renamed from: d */
    public final r f294965d;

    /* renamed from: e */
    public androidx.appcompat.app.m f294966e;

    /* renamed from: f */
    public n f294967f;

    public s(r rVar) {
        this.f294965d = rVar;
    }

    @Override // l0.f0
    public void a(r rVar, boolean z16) {
        androidx.appcompat.app.m mVar;
        if ((z16 || rVar == this.f294965d) && (mVar = this.f294966e) != null) {
            mVar.dismiss();
        }
    }

    @Override // l0.f0
    public boolean d(r rVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n nVar = this.f294967f;
        if (nVar.f294919i == null) {
            nVar.f294919i = new m(nVar);
        }
        this.f294965d.q(nVar.f294919i.getItem(i16), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f294967f.a(this.f294965d, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        r rVar = this.f294965d;
        if (i16 == 82 || i16 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f294966e.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f294966e.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                rVar.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return rVar.performShortcut(i16, keyEvent, 0);
    }
}
