package com.tencent.mm.plugin.pwdgroup.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import kotlin.jvm.internal.o;
import sg3.n;
import tg3.e;
import tg3.f;
import zf3.b;

/* loaded from: classes13.dex */
public class MMPwdInputView extends LinearLayout {

    /* renamed from: d */
    public final StringBuilder f145587d;

    /* renamed from: e */
    public boolean f145588e;

    /* renamed from: f */
    public int f145589f;

    /* renamed from: g */
    public ImageView f145590g;

    /* renamed from: h */
    public ImageView f145591h;

    /* renamed from: i */
    public ImageView f145592i;

    /* renamed from: m */
    public ImageView f145593m;

    /* renamed from: n */
    public e f145594n;

    public MMPwdInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public final void a() throws Resources.NotFoundException {
        StringBuilder sb6 = this.f145587d;
        if (sb6 != null) {
            this.f145589f = sb6.length();
        } else {
            this.f145589f = 0;
        }
        if (this.f145589f >= 4) {
            this.f145588e = true;
        } else {
            this.f145588e = false;
        }
        e eVar = this.f145594n;
        if (eVar != null) {
            boolean z16 = this.f145588e;
            String string = sb6.toString();
            FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = ((n) eVar).f356033a;
            facingCreateChatRoomAllInOneUI.f145546n = string;
            if (z16) {
                facingCreateChatRoomAllInOneUI.f145542g = true;
                FacingCreateChatRoomAllInOneUI.L6(facingCreateChatRoomAllInOneUI);
            }
        }
    }

    public void b() throws Resources.NotFoundException {
        int i16 = this.f145589f;
        if (i16 > 0) {
            this.f145587d.delete(0, i16);
        }
        a();
        c();
    }

    public final void c() {
        for (int i16 = 0; i16 < 4; i16++) {
            String str = this.f145589f > i16 ? this.f145587d.toString().charAt(i16) + "" : "";
            if (i16 == 0) {
                d(this.f145590g, str);
                Context context = getContext();
                o.g(context, "context");
                z zVar = z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((b) zVar.a((AppCompatActivity) context).a(b.class)).setValue("title_num_1", str);
                m2.j("MicroMsg.Facing.MMPwdInputView", "1, number = " + str, null);
            } else if (i16 == 1) {
                d(this.f145591h, str);
                Context context2 = getContext();
                o.g(context2, "context");
                z zVar2 = z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((b) zVar2.a((AppCompatActivity) context2).a(b.class)).setValue("title_num_2", str);
                m2.j("MicroMsg.Facing.MMPwdInputView", "2, number = " + str, null);
            } else if (i16 == 2) {
                d(this.f145592i, str);
                Context context3 = getContext();
                o.g(context3, "context");
                z zVar3 = z.f207384a;
                if (!(context3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((b) zVar3.a((AppCompatActivity) context3).a(b.class)).setValue("title_num_3", str);
                m2.j("MicroMsg.Facing.MMPwdInputView", "3, number = " + str, null);
            } else if (i16 != 3) {
                continue;
            } else {
                d(this.f145593m, str);
                Context context4 = getContext();
                o.g(context4, "context");
                z zVar4 = z.f207384a;
                if (!(context4 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((b) zVar4.a((AppCompatActivity) context4).a(b.class)).setValue("title_num_4", str);
                m2.j("MicroMsg.Facing.MMPwdInputView", "4, number = " + str, null);
            }
        }
    }

    public final void d(ImageView imageView, String str) {
        if (imageView == null) {
            return;
        }
        if (str.equals("0")) {
            imageView.setImageResource(R.drawable.bvx);
            return;
        }
        if (str.equals("1")) {
            imageView.setImageResource(R.drawable.bvy);
            return;
        }
        if (str.equals("2")) {
            imageView.setImageResource(R.drawable.bvz);
            return;
        }
        if (str.equals("3")) {
            imageView.setImageResource(R.drawable.bw0);
            return;
        }
        if (str.equals("4")) {
            imageView.setImageResource(R.drawable.bw1);
            return;
        }
        if (str.equals("5")) {
            imageView.setImageResource(R.drawable.bw2);
            return;
        }
        if (str.equals("6")) {
            imageView.setImageResource(R.drawable.bw3);
            return;
        }
        if (str.equals("7")) {
            imageView.setImageResource(R.drawable.bw4);
            return;
        }
        if (str.equals("8")) {
            imageView.setImageResource(R.drawable.bw5);
        } else if (str.equals("9")) {
            imageView.setImageResource(R.drawable.bw6);
        } else {
            imageView.setImageResource(R.drawable.bw7);
        }
    }

    public void setNumberStyle(f fVar) {
    }

    public void setNumberWidth(int i16) {
        ImageView imageView = this.f145590g;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = i16;
            this.f145590g.setLayoutParams(layoutParams);
            this.f145591h.setLayoutParams(layoutParams);
            this.f145592i.setLayoutParams(layoutParams);
            this.f145593m.setLayoutParams(layoutParams);
        }
    }

    public void setOnFinishInputListener(e eVar) {
        this.f145594n = eVar;
    }

    public MMPwdInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f145587d = new StringBuilder();
        this.f145588e = false;
        View viewInflate = View.inflate(getContext(), R.layout.cba, null);
        this.f145590g = (ImageView) viewInflate.findViewById(R.id.g6k);
        this.f145591h = (ImageView) viewInflate.findViewById(R.id.mfv);
        this.f145592i = (ImageView) viewInflate.findViewById(R.id.o5y);
        this.f145593m = (ImageView) viewInflate.findViewById(R.id.gd6);
        this.f145590g.setImageResource(R.drawable.bw7);
        this.f145591h.setImageResource(R.drawable.bw7);
        this.f145592i.setImageResource(R.drawable.bw7);
        this.f145593m.setImageResource(R.drawable.bw7);
        addView(viewInflate);
    }
}
