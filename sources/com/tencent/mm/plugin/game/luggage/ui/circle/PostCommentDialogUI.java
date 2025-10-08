package com.tencent.mm.plugin.game.luggage.ui.circle;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.game.api.GameInputConfig;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.e5;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.y9;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import org.json.JSONObject;
import ov2.a0;
import ov2.b0;
import ov2.c0;
import ov2.d0;
import ov2.e0;
import ov2.f0;
import ov2.g0;
import ov2.h0;
import ov2.i0;
import ov2.j0;
import ov2.k0;
import ov2.s;
import ov2.t;
import ov2.u;
import ov2.v;
import ov2.w;
import ov2.y;
import ov2.z;
import s65.x;
import u3.e;
import u3.f;
import vt2.u0;
import vt2.w0;
import vt2.x0;
import vt2.y0;
import wk5.n0;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "ov2/s", "a", "b", "c", "d", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes9.dex */
public final class PostCommentDialogUI extends MMActivity {
    public static final /* synthetic */ int H = 0;
    public boolean A;
    public boolean B;
    public int D;

    /* renamed from: e, reason: collision with root package name */
    public ChatFooterPanel f131583e;

    /* renamed from: f, reason: collision with root package name */
    public MMEditText f131584f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f131585g;

    /* renamed from: h, reason: collision with root package name */
    public InputPanelLinearLayout f131586h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f131587i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f131588m;

    /* renamed from: n, reason: collision with root package name */
    public Button f131589n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f131590o;

    /* renamed from: p, reason: collision with root package name */
    public View f131591p;

    /* renamed from: q, reason: collision with root package name */
    public View f131592q;

    /* renamed from: r, reason: collision with root package name */
    public GameEmojiPickView f131593r;

    /* renamed from: s, reason: collision with root package name */
    public AtSomeoneView f131594s;

    /* renamed from: t, reason: collision with root package name */
    public GameInputConfig f131595t;

    /* renamed from: u, reason: collision with root package name */
    public IEmojiInfo f131596u;

    /* renamed from: v, reason: collision with root package name */
    public String f131597v;

    /* renamed from: y, reason: collision with root package name */
    public boolean f131600y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f131601z;

    /* renamed from: w, reason: collision with root package name */
    public final g f131598w = h.a(new d0(this));

    /* renamed from: x, reason: collision with root package name */
    public final g f131599x = h.a(new t(this));
    public boolean C = true;
    public final s E = new s();
    public boolean F = true;
    public int G = 1000;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$a;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Landroid/os/Bundle;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
    public static final class a implements j {
        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, r rVar) {
            IPCString iPCString = (IPCString) obj;
            if (iPCString == null) {
                return;
            }
            x0.f386125a.a(iPCString.f64406d, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$b;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
    public static final class b implements j {
        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, r rVar) {
            Bundle bundle = (Bundle) obj;
            if (bundle == null) {
                return;
            }
            String string = bundle.getString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY);
            String string2 = bundle.getString("jsonData");
            if (string == null || string2 == null) {
                return;
            }
            x0.f386125a.a(string, new JSONObject(string2));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$c;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Landroid/os/Bundle;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
    public static final class c implements j {
        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, r rVar) {
            IPCString iPCString = (IPCString) obj;
            if (iPCString == null) {
                return;
            }
            y0 y0Var = x0.f386125a;
            y0Var.f386126a.remove(iPCString.f64406d);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$d;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
    public static final class d implements j {
        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, r rVar) {
            Bundle bundle = (Bundle) obj;
            if (bundle == null) {
                return;
            }
            String string = bundle.getString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY);
            if (string == null || string.length() == 0) {
                return;
            }
            y0 y0Var = x0.f386125a;
            u0 u0Var = new u0(bundle.getString(MimeTypes.BASE_TYPE_TEXT, ""), bundle.getInt("inputTop", 0), bundle.getInt("inputHeight", 0), bundle.getBoolean("isKeyboardShow", false));
            w0 w0Var = (w0) y0Var.f386126a.get(string);
            if (w0Var != null) {
                w0Var.a(u0Var);
            }
        }
    }

    public static final void K6(PostCommentDialogUI postCommentDialogUI) {
        ChatFooterPanel chatFooterPanel = postCommentDialogUI.f131583e;
        if (chatFooterPanel == null) {
            o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel.h();
        ChatFooterPanel chatFooterPanel2 = postCommentDialogUI.f131583e;
        if (chatFooterPanel2 == null) {
            o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel2.setVisibility(8);
        ImageView imageView = postCommentDialogUI.f131585g;
        if (imageView != null) {
            postCommentDialogUI.L6(imageView, R.raw.game_comment_smiley, postCommentDialogUI.D);
        } else {
            o.o("ivSmileyIcon");
            throw null;
        }
    }

    public final void L6(ImageView imageView, int i16, int i17) {
        if (i17 == 0) {
            if (i16 == -1) {
                Drawable drawable = imageView.getDrawable();
                Object obj = u3.j.f369215a;
                gk.f(drawable, f.a(this, R.color.f35552f5));
                imageView.setImageDrawable(drawable);
                return;
            }
            Object obj2 = u3.j.f369215a;
            Drawable drawableB = e.b(this, i16);
            if (drawableB != null) {
                gk.f(drawableB, f.a(this, R.color.f35552f5));
                imageView.setImageDrawable(drawableB);
                return;
            }
            return;
        }
        if (i17 == 1) {
            if (i16 == -1) {
                Drawable drawable2 = imageView.getDrawable();
                Object obj3 = u3.j.f369215a;
                gk.f(drawable2, f.a(this, R.color.f35554f7));
                imageView.setImageDrawable(drawable2);
                return;
            }
            Object obj4 = u3.j.f369215a;
            Drawable drawableB2 = e.b(this, i16);
            if (drawableB2 != null) {
                gk.f(drawableB2, f.a(this, R.color.f35554f7));
                imageView.setImageDrawable(drawableB2);
                return;
            }
            return;
        }
        if (i17 != 2) {
            return;
        }
        if (i16 == -1) {
            Drawable drawable3 = imageView.getDrawable();
            Object obj5 = u3.j.f369215a;
            gk.f(drawable3, f.a(this, R.color.aaz));
            imageView.setImageDrawable(drawable3);
            return;
        }
        Object obj6 = u3.j.f369215a;
        Drawable drawableB3 = e.b(this, i16);
        if (drawableB3 != null) {
            gk.f(drawableB3, f.a(this, R.color.aaz));
            imageView.setImageDrawable(drawableB3);
        }
    }

    public final void M6(int i16, boolean z16, String userName) {
        Integer num;
        o.g(userName, "userName");
        MMEditText mMEditText = this.f131584f;
        if (mMEditText == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        Editable text = mMEditText.getText();
        o.f(text, "getText(...)");
        String string = text.subSequence(0, i16).toString();
        int iL = n0.L(string, '@', 0, false, 6, null);
        if (iL >= string.length() || iL < 0) {
            return;
        }
        String strSubstring = string.substring(0, iL);
        o.f(strSubstring, "substring(...)");
        MMEditText mMEditText2 = this.f131584f;
        if (mMEditText2 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        Editable text2 = mMEditText2.getText();
        o.f(text2, "getText(...)");
        String string2 = text2.subSequence(i16, text2.length()).toString();
        s sVar = this.E;
        sVar.getClass();
        sVar.f322668b = "";
        sVar.f322667a = false;
        int i17 = i16 - iL;
        if (o.b(userName, "")) {
            for (Map.Entry entry : sVar.f322671e.entrySet()) {
                if (((Number) ((l) entry.getValue()).f319907d).intValue() == iL) {
                    userName = (String) entry.getKey();
                }
            }
        }
        ((ArrayList) sVar.f322669c).remove(userName);
        sVar.f322671e.remove(userName);
        if (!z16 && (num = (Integer) sVar.f322670d.get(userName)) != null) {
            N6().j1(num.intValue());
        }
        sVar.f322670d.remove(userName);
        for (Map.Entry entry2 : sVar.f322671e.entrySet()) {
            if (((Number) ((l) entry2.getValue()).f319907d).intValue() >= i16) {
                entry2.setValue(new l(Integer.valueOf(((Number) ((l) entry2.getValue()).f319907d).intValue() - i17), Integer.valueOf(((Number) ((l) entry2.getValue()).f319908e).intValue() - i17)));
            }
        }
        SpannableString spannableString = new SpannableString(strSubstring + string2);
        try {
            for (Map.Entry entry3 : sVar.f322671e.entrySet()) {
                spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(R.color.f36015s9)), ((Number) ((l) entry3.getValue()).f319907d).intValue(), ((Number) ((l) entry3.getValue()).f319908e).intValue(), 33);
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        CharSequence charSequenceA = z05.d.a(getContext(), spannableString);
        MMEditText mMEditText3 = this.f131584f;
        if (mMEditText3 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText3.setText(charSequenceA);
        MMEditText mMEditText4 = this.f131584f;
        if (mMEditText4 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText4.setSelection(iL);
        if (((ArrayList) sVar.f322669c).size() == 0) {
            P6();
        }
    }

    public final AtSomeoneView N6() {
        AtSomeoneView atSomeoneView = this.f131594s;
        if (atSomeoneView != null) {
            return atSomeoneView;
        }
        o.o("atSomeoneView");
        throw null;
    }

    public final GameEmojiPickView O6() {
        GameEmojiPickView gameEmojiPickView = this.f131593r;
        if (gameEmojiPickView != null) {
            return gameEmojiPickView;
        }
        o.o("quickPickEmoji");
        throw null;
    }

    public final void P6() {
        GameInputConfig gameInputConfig = this.f131595t;
        if (gameInputConfig != null && gameInputConfig.canShowAtSomeoneView) {
            View view = this.f131591p;
            if (view == null) {
                o.o("atSomeoneLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI", "hideAtSomeoneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI", "hideAtSomeoneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById = findViewById(R.id.giq);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI", "hideAtSomeoneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI", "hideAtSomeoneView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s sVar = this.E;
            sVar.f322670d.clear();
            N6().setSelectedDatas(sVar.f322669c);
            sVar.f322668b = "";
            this.F = true;
            sVar.f322667a = false;
        }
    }

    public final void Q6(String text) {
        o.g(text, "text");
        AppCompatActivity context = getContext();
        MMEditText mMEditText = this.f131584f;
        if (mMEditText == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        String string = mMEditText.getText().toString();
        MMEditText mMEditText2 = this.f131584f;
        if (mMEditText2 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        int iD = z05.d.d(context, string, mMEditText2.getSelectionStart());
        AppCompatActivity context2 = getContext();
        MMEditText mMEditText3 = this.f131584f;
        if (mMEditText3 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        String string2 = mMEditText3.getText().toString();
        MMEditText mMEditText4 = this.f131584f;
        if (mMEditText4 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        int iD2 = z05.d.d(context2, string2, mMEditText4.getSelectionEnd());
        MMEditText mMEditText5 = this.f131584f;
        if (mMEditText5 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        StringBuffer stringBuffer = new StringBuffer(mMEditText5.getText());
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = false;
        sb6.append(stringBuffer.substring(0, iD));
        sb6.append(text);
        sb6.append(stringBuffer.substring(iD2, stringBuffer.length()));
        String string3 = sb6.toString();
        int max = -1;
        if (eo.h.c(21)) {
            MMEditText mMEditText6 = this.f131584f;
            if (mMEditText6 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            InputFilter[] filters = mMEditText6.getFilters();
            o.f(filters, "getFilters(...)");
            for (InputFilter inputFilter : filters) {
                if (inputFilter instanceof InputFilter.LengthFilter) {
                    max = ((InputFilter.LengthFilter) inputFilter).getMax();
                }
            }
        }
        s sVar = this.E;
        for (Map.Entry entry : sVar.f322671e.entrySet()) {
            if (iD <= ((Number) ((l) entry.getValue()).f319907d).intValue()) {
                entry.setValue(new l(Integer.valueOf(((Number) ((l) entry.getValue()).f319907d).intValue() + text.length()), Integer.valueOf(((Number) ((l) entry.getValue()).f319908e).intValue() + text.length())));
            }
        }
        int length = iD + text.length();
        if (1 <= max && max < length) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        SpannableString spannableString = new SpannableString(string3);
        try {
            for (Map.Entry entry2 : sVar.f322671e.entrySet()) {
                spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(R.color.f36015s9)), ((Number) ((l) entry2.getValue()).f319907d).intValue(), ((Number) ((l) entry2.getValue()).f319908e).intValue(), 33);
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        MMEditText mMEditText7 = this.f131584f;
        if (mMEditText7 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText7.setText(z05.d.a(getContext(), spannableString));
        MMEditText mMEditText8 = this.f131584f;
        if (mMEditText8 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText8.setSelection(length);
    }

    public final void R6() {
        if (!this.B) {
            S6();
            return;
        }
        this.A = true;
        MMEditText mMEditText = this.f131584f;
        if (mMEditText == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        Object systemService = mMEditText.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(mMEditText.getWindowToken(), 0);
        }
        P6();
    }

    public final void S6() {
        Intent intent = new Intent();
        intent.putExtra("key_can_select_video_and_pic", true);
        intent.putExtra("key_send_raw_image", false);
        intent.putExtra("max_select_count", 1);
        intent.putExtra("query_source_type", 15);
        intent.putExtra("query_media_type", 1);
        intent.putExtra("show_header_view", false);
        intent.putExtra("game_haowan_ignore_video_preview", true);
        intent.addFlags(67108864);
        oq4.l.n(getContext(), "game", ".media.GamePublishGalleryUI", intent, CdnLogic.kMediaTypeBeatificFile);
    }

    public final void T6(IEmojiInfo iEmojiInfo) {
        String str = this.f131597v;
        String string = str == null || str.length() == 0 ? getString(R.string.fmc) : getString(R.string.f48056fm4);
        o.d(string);
        String str2 = this.f131597v;
        String string2 = str2 == null || str2.length() == 0 ? getString(R.string.fpp) : getString(R.string.f48073fp4);
        o.d(string2);
        r1 r1Var = new r1(getContext());
        r1Var.g(string);
        r1Var.p(false);
        r1Var.a(true);
        r1Var.n(string2);
        r1Var.l(new k0(this, iEmojiInfo));
        r1Var.j(getString(R.string.f46319sg));
        r1Var.o();
    }

    public final void U6(IEmojiInfo iEmojiInfo) {
        this.f131596u = iEmojiInfo;
        if (iEmojiInfo == null) {
            ImageView imageView = this.f131590o;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            } else {
                o.o("ivPicPlaceholder");
                throw null;
            }
        }
        ImageView imageView2 = this.f131590o;
        if (imageView2 == null) {
            o.o("ivPicPlaceholder");
            throw null;
        }
        imageView2.setImageBitmap(iEmojiInfo.c0(this));
        ImageView imageView3 = this.f131590o;
        if (imageView3 == null) {
            o.o("ivPicPlaceholder");
            throw null;
        }
        imageView3.setVisibility(0);
        this.f131597v = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(-1, R.anim.f34695d6);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bfn;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 10011 && i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("CropImage_OutputPath_List") : null;
            if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                return;
            }
            o.d(stringArrayListExtra);
            String str = stringArrayListExtra.get(0);
            this.f131597v = str;
            this.f131596u = null;
            int iA = x.a(this, 32.0f);
            Bitmap bitmapQ = com.tencent.mm.sdk.platformtools.x.q(str, iA, iA, true, false);
            if (bitmapQ != null) {
                ImageView imageView = this.f131590o;
                if (imageView == null) {
                    o.o("ivPicPlaceholder");
                    throw null;
                }
                imageView.setImageBitmap(bitmapQ);
                ImageView imageView2 = this.f131590o;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                } else {
                    o.o("ivPicPlaceholder");
                    throw null;
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        setTransparentTheme(true);
        customfixStatusbar(true);
        super.onCreate(bundle);
        y9 controller = getController();
        Object obj = u3.j.f369215a;
        controller.H0(f.a(this, R.color.a9e));
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        GameInputConfig gameInputConfig = (GameInputConfig) getIntent().getParcelableExtra("game_center_input_config");
        this.f131595t = gameInputConfig;
        if (gameInputConfig != null) {
            this.C = gameInputConfig.isToolsProcess;
            this.D = gameInputConfig.forceUserInterfaceStyle;
            this.G = gameInputConfig.maxInputCharsCount * 2;
        }
        View viewFindViewById = findViewById(R.id.go8);
        o.f(viewFindViewById, "findViewById(...)");
        this.f131593r = (GameEmojiPickView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f42923lz2);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f131588m = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f40007a60);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f131591p = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f40008a61);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f131594s = (AtSomeoneView) viewFindViewById4;
        GameInputConfig gameInputConfig2 = this.f131595t;
        if (gameInputConfig2 != null && gameInputConfig2.canShowAtSomeoneView) {
            Bundle bundle2 = new Bundle();
            GameInputConfig gameInputConfig3 = this.f131595t;
            bundle2.putString("contentId", gameInputConfig3 != null ? gameInputConfig3.atContentId : null);
            GameInputConfig gameInputConfig4 = this.f131595t;
            if (gameInputConfig4 != null && (str = gameInputConfig4.atContext) != null) {
                byte[] bytes = str.getBytes(wk5.c.f393260a);
                o.f(bytes, "getBytes(...)");
                bundle2.putByteArray("context", bytes);
            }
            GameInputConfig gameInputConfig5 = this.f131595t;
            if (gameInputConfig5 != null) {
                bundle2.putInt("limit", gameInputConfig5.atLimit);
            }
            AtSomeoneView atSomeoneViewN6 = N6();
            atSomeoneViewN6.f131560h2 = bundle2;
            atSomeoneViewN6.k1(null);
            N6().setOnItemClickListener(new u(this));
        }
        LinearLayout linearLayout = this.f131588m;
        if (linearLayout == null) {
            o.o("replyBox");
            throw null;
        }
        int i16 = this.D;
        if (i16 == 1) {
            linearLayout.getBackground().setColorFilter(new PorterDuffColorFilter(f.a(this, R.color.aaz), PorterDuff.Mode.DARKEN));
        } else if (i16 == 2) {
            linearLayout.getBackground().setColorFilter(new PorterDuffColorFilter(f.a(this, R.color.f35355w), PorterDuff.Mode.DARKEN));
        }
        View viewFindViewById5 = findViewById(R.id.gjb);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f131584f = (MMEditText) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.p1v);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f131592q = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.i2m);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f131586h = (InputPanelLinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.hnt);
        o.f(viewFindViewById8, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById8;
        this.f131585g = imageView;
        L6(imageView, -1, this.D);
        View viewFindViewById9 = findViewById(R.id.f41862hn3);
        o.f(viewFindViewById9, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById9;
        this.f131587i = imageView2;
        L6(imageView2, -1, this.D);
        View viewFindViewById10 = findViewById(R.id.azi);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f131589n = (Button) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.hky);
        o.f(viewFindViewById11, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById11;
        this.f131590o = imageView3;
        imageView3.setOnClickListener(new v(this));
        ImageView imageView4 = this.f131587i;
        if (imageView4 == null) {
            o.o("ivPicIcon");
            throw null;
        }
        imageView4.setOnClickListener(new w(this));
        GameInputConfig gameInputConfig6 = this.f131595t;
        if (gameInputConfig6 != null && gameInputConfig6.hideImgBtn) {
            ImageView imageView5 = this.f131587i;
            if (imageView5 == null) {
                o.o("ivPicIcon");
                throw null;
            }
            imageView5.setVisibility(8);
        }
        View view = this.f131592q;
        if (view == null) {
            o.o("viewPlaceHolderTop");
            throw null;
        }
        view.setOnClickListener(new ov2.x(this));
        Button button = this.f131589n;
        if (button == null) {
            o.o("btSendComment");
            throw null;
        }
        Map map = (Map) ((n) this.f131599x).getValue();
        GameInputConfig gameInputConfig7 = this.f131595t;
        button.setText((CharSequence) map.get(gameInputConfig7 != null ? gameInputConfig7.returnKeyType : null));
        Button button2 = this.f131589n;
        if (button2 == null) {
            o.o("btSendComment");
            throw null;
        }
        button2.setOnClickListener(new y(this));
        GameInputConfig gameInputConfig8 = this.f131595t;
        if (gameInputConfig8 != null) {
            String str2 = gameInputConfig8.textPlaceHolder;
            if (str2 != null) {
                MMEditText mMEditText = this.f131584f;
                if (mMEditText == null) {
                    o.o("gameCommentInputTxt");
                    throw null;
                }
                mMEditText.setHint(str2);
            }
            int i17 = gameInputConfig8.maxInputCharsCo;
            if (i17 > 0) {
                MMEditText mMEditText2 = this.f131584f;
                if (mMEditText2 == null) {
                    o.o("gameCommentInputTxt");
                    throw null;
                }
                mMEditText2.setMaxEms(i17);
            }
            String str3 = gameInputConfig8.contentText;
            if (!(str3 == null || str3.length() == 0)) {
                MMEditText mMEditText3 = this.f131584f;
                if (mMEditText3 == null) {
                    o.o("gameCommentInputTxt");
                    throw null;
                }
                mMEditText3.m(gameInputConfig8.contentText);
            }
        }
        c0 c0Var = new c0(this);
        GameInputConfig gameInputConfig9 = this.f131595t;
        if (gameInputConfig9 != null && gameInputConfig9.canShowAtSomeoneView) {
            MMEditText mMEditText4 = this.f131584f;
            if (mMEditText4 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            mMEditText4.setOnClickListener(new z(this));
            MMEditText mMEditText5 = this.f131584f;
            if (mMEditText5 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            mMEditText5.setSelectionChangedListener(new a0(this));
        }
        GameInputConfig gameInputConfig10 = this.f131595t;
        String str4 = gameInputConfig10 != null ? gameInputConfig10.quickEmojiList : null;
        if (!(str4 == null || str4.length() == 0)) {
            GameEmojiPickView gameEmojiPickViewO6 = O6();
            GameInputConfig gameInputConfig11 = this.f131595t;
            gameEmojiPickViewO6.setEmojiStr(String.valueOf(gameInputConfig11 != null ? gameInputConfig11.quickEmojiList : null));
        }
        O6().setOnTextOperationListener(c0Var);
        GameEmojiPickView gameEmojiPickViewO62 = O6();
        LinkedList linkedList = gameEmojiPickViewO62.f131577h;
        Object obj2 = gameEmojiPickViewO62.f131574e;
        ((gq.y) obj2).A(linkedList);
        ((c2) obj2).notifyDataSetChanged();
        GameEmojiPickView gameEmojiPickViewO63 = O6();
        GameInputConfig gameInputConfig12 = this.f131595t;
        gameEmojiPickViewO63.setCanShowEmoji(gameInputConfig12 != null && gameInputConfig12.showEmojiQuickInputView);
        int i18 = this.D;
        if (i18 == 1) {
            O6().setBackgroundColor(f.a(this, R.color.f35999rt));
            InputPanelLinearLayout inputPanelLinearLayout = this.f131586h;
            if (inputPanelLinearLayout == null) {
                o.o("linearRoot");
                throw null;
            }
            inputPanelLinearLayout.setBackgroundColor(f.a(this, R.color.f35999rt));
            MMEditText mMEditText6 = this.f131584f;
            if (mMEditText6 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            mMEditText6.setBackgroundColor(f.a(this, R.color.aaz));
            MMEditText mMEditText7 = this.f131584f;
            if (mMEditText7 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            mMEditText7.setTextColor(f.a(this, R.color.f35554f7));
        } else if (i18 == 2) {
            O6().setBackgroundColor(f.a(this, R.color.f35354v));
            InputPanelLinearLayout inputPanelLinearLayout2 = this.f131586h;
            if (inputPanelLinearLayout2 == null) {
                o.o("linearRoot");
                throw null;
            }
            inputPanelLinearLayout2.setBackgroundColor(f.a(this, R.color.f35354v));
            MMEditText mMEditText8 = this.f131584f;
            if (mMEditText8 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            mMEditText8.setBackgroundColor(f.a(this, R.color.f35355w));
            MMEditText mMEditText9 = this.f131584f;
            if (mMEditText9 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            mMEditText9.setTextColor(f.a(this, R.color.aaz));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b0(this, this.G, o3.MODE_CHINESE_AS_2));
        MMEditText mMEditText10 = this.f131584f;
        if (mMEditText10 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        a45.f fVarB = a45.f.b(mMEditText10);
        int i19 = this.G;
        fVarB.f1004f = 0;
        fVarB.f1003e = i19;
        fVarB.f1006h = arrayList;
        fVarB.d(null);
        MMEditText mMEditText11 = this.f131584f;
        if (mMEditText11 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText11.addTextChangedListener(new e0(this));
        if (t5.a() == null) {
            this.f131583e = new e5(this);
        } else {
            ChatFooterPanel chatFooterPanelC = this.D == 2 ? vj.y9.c(this, true) : ((gz.b0) t5.a()).aa(this);
            this.f131583e = chatFooterPanelC;
            chatFooterPanelC.setShowGame(false);
            chatFooterPanelC.o(false, false);
            GameInputConfig gameInputConfig13 = this.f131595t;
            String str5 = gameInputConfig13 != null ? gameInputConfig13.emoticonBoardViewType : null;
            if (o.b(str5, "emojiCustomCommon")) {
                chatFooterPanelC.p(true, false);
                chatFooterPanelC.setShowStore(true);
                chatFooterPanelC.setShowSearch(true);
            } else if (o.b(str5, "emojiNoCustomCommon")) {
                chatFooterPanelC.p(false, false);
                chatFooterPanelC.setShowStore(true);
                chatFooterPanelC.setShowSearch(true);
            } else {
                chatFooterPanelC.p(false, false);
                chatFooterPanelC.setShowStore(false);
                chatFooterPanelC.setShowSearch(false);
            }
            chatFooterPanelC.setShowSmiley(true);
            chatFooterPanelC.setTalkerName("");
            int i26 = ChatFooterPanel.f179466e;
            chatFooterPanelC.setEntranceScene(102);
            MMEditText mMEditText12 = this.f131584f;
            if (mMEditText12 == null) {
                o.o("gameCommentInputTxt");
                throw null;
            }
            chatFooterPanelC.setToSendText(mMEditText12.getText().toString());
            chatFooterPanelC.setOnTextOperationListener(new h0(chatFooterPanelC, this));
            ChatFooterPanel chatFooterPanel = this.f131583e;
            if (chatFooterPanel == null) {
                o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel.setCallback(new i0(this));
            ChatFooterPanel chatFooterPanel2 = this.f131583e;
            if (chatFooterPanel2 == null) {
                o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel2.setVisibility(8);
            InputPanelLinearLayout inputPanelLinearLayout3 = this.f131586h;
            if (inputPanelLinearLayout3 == null) {
                o.o("linearRoot");
                throw null;
            }
            ChatFooterPanel chatFooterPanel3 = this.f131583e;
            if (chatFooterPanel3 == null) {
                o.o("smileyPanel");
                throw null;
            }
            inputPanelLinearLayout3.addView(chatFooterPanel3, -1, d2.g(getContext()));
        }
        MMEditText mMEditText13 = this.f131584f;
        if (mMEditText13 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        mMEditText13.setOnTouchListener(new f0(this));
        ImageView imageView6 = this.f131585g;
        if (imageView6 == null) {
            o.o("ivSmileyIcon");
            throw null;
        }
        imageView6.setOnClickListener(new g0(this));
        String str6 = (String) ((n) this.f131598w).getValue();
        o.f(str6, "<get-defaultViewType>(...)");
        if (o.b(str6, "image")) {
            R6();
            return;
        }
        if (o.b(str6, "emoticon")) {
            ImageView imageView7 = this.f131585g;
            if (imageView7 == null) {
                o.o("ivSmileyIcon");
                throw null;
            }
            imageView7.performClick();
            O6().setVisibility(8);
            return;
        }
        MMEditText mMEditText14 = this.f131584f;
        if (mMEditText14 == null) {
            o.o("gameCommentInputTxt");
            throw null;
        }
        Object systemService = mMEditText14.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            mMEditText14.requestFocus();
            inputMethodManager.showSoftInput(mMEditText14, 0);
        }
        O6().setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        String str;
        super.onDestroy();
        GameInputConfig gameInputConfig = this.f131595t;
        if (gameInputConfig == null || (str = gameInputConfig.identifier) == null) {
            return;
        }
        if (this.C) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182651c, new IPCString(str), c.class, null);
        } else {
            x0.f386125a.f386126a.remove(str);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        InputPanelLinearLayout inputPanelLinearLayout = this.f131586h;
        if (inputPanelLinearLayout != null) {
            inputPanelLinearLayout.a(new j0(this));
        } else {
            o.o("linearRoot");
            throw null;
        }
    }
}
