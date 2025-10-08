package hp1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class d6 extends ep1.z2 {

    /* renamed from: f, reason: collision with root package name */
    public final int f263905f;

    /* renamed from: g, reason: collision with root package name */
    public int f263906g;

    /* renamed from: h, reason: collision with root package name */
    public String f263907h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263908i;

    public d6(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        this.f263908i = walletCollectQrCodeUI;
        this.f263905f = i16;
    }

    @Override // ep1.z2
    public void a() {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263908i;
        ep1.b3 b3Var = walletCollectQrCodeUI.f91022i;
        this.f222934d = b3Var.f222691g;
        this.f222935e = b3Var.f222693h;
        b3Var.f222683c.setOnClickListener(new b6(this));
        walletCollectQrCodeUI.f91022i.f222682b0.setOnClickListener(new c6(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        int i16 = this.f263905f;
        if (i16 == 4 || i16 == 5) {
            this.f263907h = "facingreceiveremerchantapplydot";
            this.f263906g = 40;
        } else {
            this.f263907h = "facingreceiveremerchantdot";
            this.f263906g = 41;
        }
        return this.f263907h;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f263908i.f91021h.f222683c;
    }

    @Override // ep1.z2, com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        ImageView imageView = this.f222935e;
        if (imageView != null) {
            if (!z16) {
                imageView.setVisibility(8);
            } else if (this.f263908i.f91018e == 2) {
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().a(this.f263906g);
                this.f222935e.setVisibility(8);
            } else {
                imageView.setVisibility(0);
            }
        }
        TextView textView = this.f222934d;
        if (textView == null) {
            return true;
        }
        textView.setVisibility(8);
        return true;
    }

    @Override // ep1.z2, com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        TextView textView = this.f222934d;
        if (textView != null) {
            if (!z16) {
                textView.setVisibility(8);
            } else if (this.f263908i.f91018e == 2) {
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().a(this.f263906g);
                this.f222934d.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        ImageView imageView = this.f222935e;
        if (imageView == null) {
            return true;
        }
        imageView.setVisibility(8);
        return true;
    }
}
