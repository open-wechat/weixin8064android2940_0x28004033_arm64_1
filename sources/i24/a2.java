package i24;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.autogen.mmdata.rpt.StoryPageExposeStruct;
import com.tencent.mm.plugin.story.ui.view.StoryActionView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgInputView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class a2 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ boolean f266375d;

    /* renamed from: e */
    public final /* synthetic */ StoryMsgView f266376e;

    /* renamed from: f */
    public final /* synthetic */ int f266377f;

    public a2(boolean z16, StoryMsgView storyMsgView, int i16) {
        this.f266375d = z16;
        this.f266376e = storyMsgView;
        this.f266377f = i16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) throws Resources.NotFoundException {
        List arrayList;
        List arrayList2;
        List arrayList3;
        String string;
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f266375d) {
            return;
        }
        StoryMsgView storyMsgView = this.f266376e;
        View view = storyMsgView.f162126i;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryMsgView$animateOpen$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryMsgView$animateOpen$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = storyMsgView.f162132r;
        ArrayList arrayList5 = storyMsgView.f162130p;
        int i16 = this.f266377f;
        if (z16) {
            storyMsgView.f162123f.setCurrentItem(i16);
            StoryMsgListView storyMsgListView = (StoryMsgListView) arrayList5.get(0);
            z14.a aVar = storyMsgView.f162131q;
            if (aVar == null || (arrayList2 = aVar.f441064j) == null) {
                arrayList2 = new ArrayList();
            }
            storyMsgListView.c(arrayList2);
            StoryMsgListView storyMsgListView2 = (StoryMsgListView) arrayList5.get(1);
            z14.a aVar2 = storyMsgView.f162131q;
            if (aVar2 == null || (arrayList3 = aVar2.f441062h) == null) {
                arrayList3 = new ArrayList();
            }
            storyMsgListView2.c(arrayList3);
            if (i16 == 0) {
                d24.d dVar = d24.d.f207627a;
                long j16 = storyMsgView.f162137w;
                if (j16 == 0) {
                    string = "";
                } else {
                    String string2 = new BigInteger(Long.toBinaryString(j16), 2).toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    StringBuffer stringBuffer = new StringBuffer(string2);
                    while (stringBuffer.length() < 25) {
                        stringBuffer.insert(0, "0");
                    }
                    string = stringBuffer.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                }
                if (d24.d.f207634h) {
                    StoryPageExposeStruct storyPageExposeStruct = d24.d.f207628b;
                    storyPageExposeStruct.f57995d = 8L;
                    storyPageExposeStruct.f57996e = storyPageExposeStruct.b("StoryId", string, true);
                    dVar.b();
                }
                d24.d.f207634h = false;
            } else {
                String str = "";
                if (i16 == 1) {
                    d24.d dVar2 = d24.d.f207627a;
                    long j17 = storyMsgView.f162137w;
                    if (j17 != 0) {
                        String string3 = new BigInteger(Long.toBinaryString(j17), 2).toString();
                        kotlin.jvm.internal.o.f(string3, "toString(...)");
                        StringBuffer stringBuffer2 = new StringBuffer(string3);
                        while (stringBuffer2.length() < 25) {
                            stringBuffer2.insert(0, "0");
                        }
                        String string4 = stringBuffer2.toString();
                        kotlin.jvm.internal.o.f(string4, "toString(...)");
                        str = string4;
                    }
                    if (d24.d.f207635i) {
                        StoryPageExposeStruct storyPageExposeStruct2 = d24.d.f207628b;
                        storyPageExposeStruct2.f57995d = 5L;
                        storyPageExposeStruct2.f57996e = storyPageExposeStruct2.b("StoryId", str, true);
                        dVar2.b();
                    }
                    d24.d.f207635i = false;
                }
            }
        } else {
            StoryMsgListView storyMsgListView3 = (StoryMsgListView) arrayList5.get(i16);
            z14.a aVar3 = storyMsgView.f162131q;
            if (aVar3 == null || (arrayList = aVar3.f441062h) == null) {
                arrayList = new ArrayList();
            }
            storyMsgListView3.c(arrayList);
            StoryMsgInputView commentInputView = storyMsgView.getCommentInputView();
            CharSequence charSequence = storyMsgView.f162139y;
            int i17 = StoryMsgInputView.f162096x;
            commentInputView.d(charSequence, "", false);
            StoryMsgInputView commentInputView2 = storyMsgView.getCommentInputView();
            z14.a aVar4 = storyMsgView.f162131q;
            LinkedList linkedList = aVar4 != null ? aVar4.f441062h : null;
            commentInputView2.e(0, linkedList == null || linkedList.isEmpty());
            storyMsgView.f162134t = storyMsgView.f162135u;
        }
        StoryActionView storyActionView = storyMsgView.f162128n;
        storyActionView.f162032w = true;
        storyActionView.f162033x = i16;
        if (storyActionView.f162027r) {
            TextView textView = storyActionView.f162023n;
            textView.setBackground(null);
            TextView textView2 = storyActionView.f162024o;
            textView2.setBackground(null);
            if (i16 == 0) {
                storyActionView.a(textView);
                storyActionView.c(textView2);
                storyActionView.d(false, textView);
            } else if (i16 == 1) {
                storyActionView.a(textView2);
                storyActionView.c(textView);
                storyActionView.d(false, textView2);
            }
        } else {
            View view2 = storyActionView.f162026q;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryActionView", "onMsgOpened", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/story/ui/view/StoryActionView", "onMsgOpened", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        di5.q onMsgPanelStateCallback = storyMsgView.getOnMsgPanelStateCallback();
        if (onMsgPanelStateCallback != null) {
            onMsgPanelStateCallback.invoke(3, Integer.valueOf(i16), Boolean.valueOf(storyMsgView.f162132r));
        }
    }
}
