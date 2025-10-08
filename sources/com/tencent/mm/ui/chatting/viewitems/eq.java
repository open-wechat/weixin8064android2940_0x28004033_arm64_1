package com.tencent.mm.ui.chatting.viewitems;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.text.SpannableStringBuilder;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecallVoiceTransTextActEvent;

/* loaded from: classes7.dex */
public class eq implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f190956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f190957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f190958f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChattingItemTranslate f190959g;

    public eq(ChattingItemTranslate chattingItemTranslate, CharSequence charSequence, long j16, int i16) {
        this.f190959g = chattingItemTranslate;
        this.f190956d = charSequence;
        this.f190957e = j16;
        this.f190958f = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        CharSequence charSequence;
        int i16;
        int i17;
        ChattingItemTranslate chattingItemTranslate = this.f190959g;
        chattingItemTranslate.f190456r.clear();
        SpannableStringBuilder spannableStringBuilder = chattingItemTranslate.f190456r;
        int i18 = chattingItemTranslate.f190450i;
        long j16 = this.f190957e;
        chattingItemTranslate.getClass();
        if (spannableStringBuilder != null && (charSequence = this.f190956d) != null && charSequence.length() != 0) {
            int length = charSequence.length();
            if (charSequence.length() >= i18) {
                int length2 = i18 + 20;
                if (length2 > charSequence.length()) {
                    length2 = charSequence.length();
                }
                i17 = i18;
                i16 = length2;
            } else {
                i16 = length;
                i17 = i16;
            }
            ae1.a aVar = new ae1.a(0, chattingItemTranslate.getResources().getColor(R.color.a0c));
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("ratio", 0.0f, 1.0f));
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new fq(chattingItemTranslate, aVar, spannableStringBuilder, charSequence, i16, i17, j16));
            valueAnimatorOfPropertyValuesHolder.addListener(new gq(chattingItemTranslate, j16, spannableStringBuilder, charSequence, i16, i17));
            valueAnimatorOfPropertyValuesHolder.setDuration(150L).start();
        }
        int i19 = chattingItemTranslate.f190450i + 20;
        int i26 = this.f190958f;
        if (i19 > i26) {
            i19 = i26;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "(%s)currentContentLength:%s newCurrentContentLength:%s endNum:%s animating:%s", Integer.valueOf(chattingItemTranslate.f190446e.hashCode()), Integer.valueOf(chattingItemTranslate.f190450i), Integer.valueOf(i19), Integer.valueOf(i26), Boolean.valueOf(chattingItemTranslate.f190451m));
        chattingItemTranslate.f190450i = i19;
        if (i26 != i19) {
            return true;
        }
        if (chattingItemTranslate.f190451m) {
            return false;
        }
        RecallVoiceTransTextActEvent recallVoiceTransTextActEvent = new RecallVoiceTransTextActEvent();
        recallVoiceTransTextActEvent.f51997g.f214118a = this.f190957e;
        recallVoiceTransTextActEvent.e();
        return false;
    }
}
