package qo4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f338529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f338530e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f338531f;

    public k1(AppCompatActivity appCompatActivity, int i16, View view) {
        this.f338529d = appCompatActivity;
        this.f338530e = i16;
        this.f338531f = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppCompatActivity appCompatActivity = this.f338529d;
        appCompatActivity.getWindow().getDecorView().setSystemUiVisibility(appCompatActivity.getWindow().getDecorView().getSystemUiVisibility() | 256);
        int i16 = this.f338530e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FullScreenHelper", "setFullScreenAfterSetContentView to contentView, height: %s", Integer.valueOf(i16));
        View view = this.f338531f;
        if (view != null) {
            view.setPadding(0, i16, 0, 0);
        }
    }
}
