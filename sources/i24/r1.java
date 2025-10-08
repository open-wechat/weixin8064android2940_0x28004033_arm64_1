package i24;

import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.autogen.mmdata.rpt.StoryPageExposeStruct;
import com.tencent.mm.plugin.story.ui.view.StoryActionView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class r1 implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266458d;

    public r1(StoryMsgView storyMsgView) {
        this.f266458d = storyMsgView;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        StoryMsgView storyMsgView = this.f266458d;
        di5.l onPageStateCallback = storyMsgView.getOnPageStateCallback();
        if (onPageStateCallback != null) {
            onPageStateCallback.invoke(Integer.valueOf(i16));
        }
        StoryActionView storyActionView = storyMsgView.f162128n;
        if (storyActionView.f162027r) {
            storyActionView.f162028s = i16;
            if (i16 == 2) {
                storyActionView.f162029t = true;
            } else if (i16 == 0) {
                storyActionView.f162031v = -1;
                storyActionView.f162029t = false;
                storyActionView.f162030u = -1.0f;
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        StoryMsgView storyMsgView = this.f266458d;
        di5.q onPageScrollCallback = storyMsgView.getOnPageScrollCallback();
        if (onPageScrollCallback != null) {
            onPageScrollCallback.invoke(Integer.valueOf(i16), Float.valueOf(f16), Integer.valueOf(i17));
        }
        StoryActionView storyActionView = storyMsgView.f162128n;
        if (storyActionView.f162027r) {
            int i18 = storyActionView.f162028s;
            TextView textView = storyActionView.f162024o;
            TextView textView2 = storyActionView.f162023n;
            if (i18 == 1 && i16 == 0) {
                int i19 = storyActionView.f162018f >>> 24;
                int i26 = storyActionView.f162019g >>> 24;
                float fMax = Math.max(Math.min(f16, 1.0f), 0.0f);
                float f17 = (i19 - i26) * fMax;
                int iMax = (Math.max(Math.min((int) (i19 - f17), i19), i26) << 24) | 16777215;
                int iMax2 = (Math.max(Math.min((int) (i26 + f17), i19), i26) << 24) | 16777215;
                float f18 = storyActionView.f162016d;
                float f19 = storyActionView.f162017e;
                float f26 = (f18 - f19) * fMax;
                float fMax2 = Math.max(Math.min(f18 - f26, f18), f19);
                float fMax3 = Math.max(Math.min(f26 + f19, f18), f19);
                textView2.setTextColor(iMax);
                textView2.setTextSize(0, fMax2);
                textView.setTextColor(iMax2);
                textView.setTextSize(0, fMax3);
            }
            float f27 = storyActionView.f162030u;
            int i27 = storyActionView.f162020h;
            if (f27 > f16) {
                storyActionView.f162031v = i27;
            } else if (f27 < f16) {
                storyActionView.f162031v = 0;
            }
            if (storyActionView.f162029t) {
                if (!(f27 == -1.0f)) {
                    if (!(f27 == 0.0f)) {
                        storyActionView.f162029t = false;
                        int i28 = storyActionView.f162031v;
                        if (i28 == 0) {
                            storyActionView.a(textView);
                            storyActionView.c(textView2);
                        } else if (i28 == i27) {
                            storyActionView.a(textView2);
                            storyActionView.c(textView);
                        }
                    }
                }
            }
            storyActionView.f162030u = f16;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        List arrayList;
        List arrayList2;
        List arrayList3;
        StoryMsgView storyMsgView = this.f266458d;
        storyMsgView.setCurPosition(i16);
        di5.p onPageSelectedCallback = storyMsgView.getOnPageSelectedCallback();
        if (onPageSelectedCallback != null) {
            onPageSelectedCallback.invoke(Integer.valueOf(i16), Boolean.valueOf(storyMsgView.f162132r));
        }
        StoryActionView storyActionView = storyMsgView.f162128n;
        if (storyActionView != null) {
            storyActionView.f162033x = i16;
            if (storyActionView.f162027r) {
                if (i16 == 0) {
                    storyActionView.d(false, storyActionView.f162023n);
                } else if (i16 == 1) {
                    storyActionView.d(false, storyActionView.f162024o);
                }
            }
        }
        boolean z16 = storyMsgView.f162132r;
        ArrayList arrayList4 = storyMsgView.f162130p;
        if (!z16) {
            StoryMsgListView storyMsgListView = (StoryMsgListView) arrayList4.get(i16);
            z14.a aVar = storyMsgView.f162131q;
            if (aVar == null || (arrayList = aVar.f441062h) == null) {
                arrayList = new ArrayList();
            }
            storyMsgListView.c(arrayList);
            return;
        }
        String string = "";
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            StoryMsgListView storyMsgListView2 = (StoryMsgListView) arrayList4.get(1);
            z14.a aVar2 = storyMsgView.f162131q;
            if (aVar2 == null || (arrayList3 = aVar2.f441062h) == null) {
                arrayList3 = new ArrayList();
            }
            storyMsgListView2.c(arrayList3);
            d24.d dVar = d24.d.f207627a;
            long j16 = storyMsgView.f162137w;
            if (j16 != 0) {
                String string2 = new BigInteger(Long.toBinaryString(j16), 2).toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                StringBuffer stringBuffer = new StringBuffer(string2);
                while (stringBuffer.length() < 25) {
                    stringBuffer.insert(0, "0");
                }
                string = stringBuffer.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            }
            if (d24.d.f207635i) {
                StoryPageExposeStruct storyPageExposeStruct = d24.d.f207628b;
                storyPageExposeStruct.f57995d = 5L;
                storyPageExposeStruct.f57996e = storyPageExposeStruct.b("StoryId", string, true);
                dVar.b();
            }
            d24.d.f207635i = false;
            return;
        }
        StoryMsgListView storyMsgListView3 = (StoryMsgListView) arrayList4.get(0);
        z14.a aVar3 = storyMsgView.f162131q;
        if (aVar3 == null || (arrayList2 = aVar3.f441064j) == null) {
            arrayList2 = new ArrayList();
        }
        storyMsgListView3.c(arrayList2);
        storyMsgView.getCommentInputView().b();
        storyMsgView.getCommentInputView().setVisibility(8);
        d24.d dVar2 = d24.d.f207627a;
        long j17 = storyMsgView.f162137w;
        if (j17 != 0) {
            String string3 = new BigInteger(Long.toBinaryString(j17), 2).toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            StringBuffer stringBuffer2 = new StringBuffer(string3);
            while (stringBuffer2.length() < 25) {
                stringBuffer2.insert(0, "0");
            }
            string = stringBuffer2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        if (d24.d.f207634h) {
            StoryPageExposeStruct storyPageExposeStruct2 = d24.d.f207628b;
            storyPageExposeStruct2.f57995d = 8L;
            storyPageExposeStruct2.f57996e = storyPageExposeStruct2.b("StoryId", string, true);
            dVar2.b();
        }
        d24.d.f207634h = false;
    }
}
