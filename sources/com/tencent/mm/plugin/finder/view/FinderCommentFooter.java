package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.emoji.FinderEmojiPickView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import wq4.k04;
import wq4.zd2;

@Metadata(d1 = {"\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u00e1\u0001B#\b\u0016\u0012\n\u0010\u00bf\u0002\u001a\u0005\u0018\u00010\u00be\u0002\u0012\n\u0010\u00c1\u0002\u001a\u0005\u0018\u00010\u00c0\u0002\u00a2\u0006\u0006\b\u00c2\u0002\u0010\u00c3\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010R\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bO\u0010\u0015\u001a\u0004\bP\u0010\u0017\"\u0004\bQ\u0010\u0019R\"\u0010V\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bS\u0010\u0015\u001a\u0004\bT\u0010\u0017\"\u0004\bU\u0010\u0019R\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010e\u001a\u00020\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010i\u001a\u00020/8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bf\u00101\u001a\u0004\bg\u00103\"\u0004\bh\u00105R\"\u0010m\u001a\u00020/8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bj\u00101\u001a\u0004\bk\u00103\"\u0004\bl\u00105R\"\u0010q\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bn\u0010\u0015\u001a\u0004\bo\u0010\u0017\"\u0004\bp\u0010\u0019R\"\u0010y\u001a\u00020r8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010}\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bz\u0010%\u001a\u0004\b{\u0010'\"\u0004\b|\u0010)R$\u0010\u0081\u0001\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0013\n\u0004\b~\u0010\u001d\u001a\u0004\b\u007f\u0010\u001f\"\u0005\b\u0080\u0001\u0010!R&\u0010\u0085\u0001\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u0082\u0001\u0010\u001d\u001a\u0005\b\u0083\u0001\u0010\u001f\"\u0005\b\u0084\u0001\u0010!R&\u0010\u0089\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u0086\u0001\u0010\u0015\u001a\u0005\b\u0087\u0001\u0010\u0017\"\u0005\b\u0088\u0001\u0010\u0019R&\u0010\u008d\u0001\u001a\u00020G8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u008a\u0001\u0010I\u001a\u0005\b\u008b\u0001\u0010K\"\u0005\b\u008c\u0001\u0010MR&\u0010\u0091\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u008e\u0001\u0010\u0015\u001a\u0005\b\u008f\u0001\u0010\u0017\"\u0005\b\u0090\u0001\u0010\u0019R&\u0010\u0095\u0001\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u0092\u0001\u0010%\u001a\u0005\b\u0093\u0001\u0010'\"\u0005\b\u0094\u0001\u0010)R&\u0010\u0099\u0001\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u0096\u0001\u0010%\u001a\u0005\b\u0097\u0001\u0010'\"\u0005\b\u0098\u0001\u0010)R&\u0010\u009d\u0001\u001a\u00020#8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u009a\u0001\u0010%\u001a\u0005\b\u009b\u0001\u0010'\"\u0005\b\u009c\u0001\u0010)R(\u0010\u00a1\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009e\u0001\u00101\u001a\u0005\b\u009f\u0001\u00103\"\u0005\b\u00a0\u0001\u00105R*\u0010\u00a9\u0001\u001a\u00030\u00a2\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0018\n\u0006\b\u00a3\u0001\u0010\u00a4\u0001\u001a\u0006\b\u00a5\u0001\u0010\u00a6\u0001\"\u0006\b\u00a7\u0001\u0010\u00a8\u0001R&\u0010\u00ad\u0001\u001a\u00020G8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u00aa\u0001\u0010I\u001a\u0005\b\u00ab\u0001\u0010K\"\u0005\b\u00ac\u0001\u0010MR&\u0010\u00b1\u0001\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u00ae\u0001\u0010\u001d\u001a\u0005\b\u00af\u0001\u0010\u001f\"\u0005\b\u00b0\u0001\u0010!R&\u0010\u00b5\u0001\u001a\u00020/8\u0006@\u0006X\u0086.\u00a2\u0006\u0015\n\u0005\b\u00b2\u0001\u00101\u001a\u0005\b\u00b3\u0001\u00103\"\u0005\b\u00b4\u0001\u00105R)\u0010\u00bb\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b6\u0001\u0010\u00ae\u0001\u001a\u0006\b\u00b7\u0001\u0010\u00b8\u0001\"\u0006\b\u00b9\u0001\u0010\u00ba\u0001R)\u0010\u00bf\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00bc\u0001\u0010\u00ae\u0001\u001a\u0006\b\u00bd\u0001\u0010\u00b8\u0001\"\u0006\b\u00be\u0001\u0010\u00ba\u0001R)\u0010\u00c3\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c0\u0001\u0010\u00ae\u0001\u001a\u0006\b\u00c1\u0001\u0010\u00b8\u0001\"\u0006\b\u00c2\u0001\u0010\u00ba\u0001R)\u0010\u00c7\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c4\u0001\u0010\u00ae\u0001\u001a\u0006\b\u00c5\u0001\u0010\u00b8\u0001\"\u0006\b\u00c6\u0001\u0010\u00ba\u0001R)\u0010\u00cb\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c8\u0001\u0010\u00ae\u0001\u001a\u0006\b\u00c9\u0001\u0010\u00b8\u0001\"\u0006\b\u00ca\u0001\u0010\u00ba\u0001R,\u0010\u00d1\u0001\u001a\u00030\u00cc\u00012\b\u0010\u00cd\u0001\u001a\u00030\u00cc\u00018\u0002@BX\u0082\u000e\u00a2\u0006\u0010\n\u0006\b\u00ce\u0001\u0010\u009e\u0001\"\u0006\b\u00cf\u0001\u0010\u00d0\u0001R,\u0010\u00d4\u0001\u001a\u00030\u00cc\u00012\b\u0010\u00cd\u0001\u001a\u00030\u00cc\u00018\u0002@BX\u0082\u000e\u00a2\u0006\u0010\n\u0006\b\u00d2\u0001\u0010\u009e\u0001\"\u0006\b\u00d3\u0001\u0010\u00d0\u0001R)\u0010\u00d7\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00d5\u0001\u0010\u00d6\u0001\u001a\u0006\b\u00d7\u0001\u0010\u00d8\u0001\"\u0006\b\u00d9\u0001\u0010\u00da\u0001R)\u0010\u00dc\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00db\u0001\u0010\u00d6\u0001\u001a\u0006\b\u00dc\u0001\u0010\u00d8\u0001\"\u0006\b\u00dd\u0001\u0010\u00da\u0001R2\u0010\u00df\u0001\u001a\u00020\u00072\u0007\u0010\u00cd\u0001\u001a\u00020\u00078\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00de\u0001\u0010\u00d6\u0001\u001a\u0006\b\u00df\u0001\u0010\u00d8\u0001\"\u0006\b\u00e0\u0001\u0010\u00da\u0001R,\u0010\u00e8\u0001\u001a\u0005\u0018\u00010\u00e1\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e2\u0001\u0010\u00e3\u0001\u001a\u0006\b\u00e4\u0001\u0010\u00e5\u0001\"\u0006\b\u00e6\u0001\u0010\u00e7\u0001R2\u0010\u00f0\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00e9\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ea\u0001\u0010\u00eb\u0001\u001a\u0006\b\u00ec\u0001\u0010\u00ed\u0001\"\u0006\b\u00ee\u0001\u0010\u00ef\u0001R2\u0010\u00f4\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00e9\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f1\u0001\u0010\u00eb\u0001\u001a\u0006\b\u00f2\u0001\u0010\u00ed\u0001\"\u0006\b\u00f3\u0001\u0010\u00ef\u0001R)\u0010\u00f8\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f5\u0001\u0010\u00ae\u0001\u001a\u0006\b\u00f6\u0001\u0010\u00b8\u0001\"\u0006\b\u00f7\u0001\u0010\u00ba\u0001R)\u0010\u00fc\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f9\u0001\u0010\u00d6\u0001\u001a\u0006\b\u00fa\u0001\u0010\u00d8\u0001\"\u0006\b\u00fb\u0001\u0010\u00da\u0001R*\u0010\u0084\u0002\u001a\u00030\u00fd\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00fe\u0001\u0010\u00ff\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002\"\u0006\b\u0082\u0002\u0010\u0083\u0002R)\u0010\u0088\u0002\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0085\u0002\u0010\u00ae\u0001\u001a\u0006\b\u0086\u0002\u0010\u00b8\u0001\"\u0006\b\u0087\u0002\u0010\u00ba\u0001R)\u0010\u008c\u0002\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0089\u0002\u0010\u00d6\u0001\u001a\u0006\b\u008a\u0002\u0010\u00d8\u0001\"\u0006\b\u008b\u0002\u0010\u00da\u0001R*\u0010\u0093\u0002\u001a\u00030\u008d\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008e\u0002\u0010\u00b2\u0001\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002\"\u0006\b\u0091\u0002\u0010\u0092\u0002R2\u0010\u0097\u0002\u001a\u00020\u000b2\u0007\u0010\u00cd\u0001\u001a\u00020\u000b8\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0094\u0002\u0010\u00ae\u0001\u001a\u0006\b\u0095\u0002\u0010\u00b8\u0001\"\u0006\b\u0096\u0002\u0010\u00ba\u0001R)\u0010\u009b\u0002\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0098\u0002\u0010\u00d6\u0001\u001a\u0006\b\u0099\u0002\u0010\u00d8\u0001\"\u0006\b\u009a\u0002\u0010\u00da\u0001R8\u0010\u00a3\u0002\u001a\u0005\u0018\u00010\u009c\u00022\n\u0010\u00cd\u0001\u001a\u0005\u0018\u00010\u009c\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010\u00a0\u0002\"\u0006\b\u00a1\u0002\u0010\u00a2\u0002R2\u0010\u00a7\u0002\u001a\u00020\u000b2\u0007\u0010\u00cd\u0001\u001a\u00020\u000b8\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a4\u0002\u0010\u00ae\u0001\u001a\u0006\b\u00a5\u0002\u0010\u00b8\u0001\"\u0006\b\u00a6\u0002\u0010\u00ba\u0001R)\u0010\u00ae\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a8\u0002\u0010\u00a9\u0002\u001a\u0006\b\u00aa\u0002\u0010\u00ab\u0002\"\u0006\b\u00ac\u0002\u0010\u00ad\u0002R)\u0010\u00b2\u0002\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00af\u0002\u0010\u00ae\u0001\u001a\u0006\b\u00b0\u0002\u0010\u00b8\u0001\"\u0006\b\u00b1\u0002\u0010\u00ba\u0001R)\u0010\u00b6\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b3\u0002\u0010\u00a9\u0002\u001a\u0006\b\u00b4\u0002\u0010\u00ab\u0002\"\u0006\b\u00b5\u0002\u0010\u00ad\u0002R+\u0010\u00bd\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b7\u0002\u0010\u00b8\u0002\u001a\u0006\b\u00b9\u0002\u0010\u00ba\u0002\"\u0006\b\u00bb\u0002\u0010\u00bc\u0002\u00a8\u0006\u00c4\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderCommentFooter;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/ui/tools/w3;", "", "", "getSelfUsername", "getSelfNickname", "", "isShowSmiley", "Loh5/f0;", "setSmileyIcon", "", "resid", "setBackgroundResource", "color", j61.q0.NAME, "", "Lwq4/k04;", "getMentionListWhenReply", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "getSwitchSceneAvatar", "()Landroid/widget/ImageView;", "setSwitchSceneAvatar", "(Landroid/widget/ImageView;)V", "switchSceneAvatar", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getSwitchSceneName", "()Landroid/widget/TextView;", "setSwitchSceneName", "(Landroid/widget/TextView;)V", "switchSceneName", "Landroid/view/View;", "f", "Landroid/view/View;", "getSwitchSceneTip", "()Landroid/view/View;", "setSwitchSceneTip", "(Landroid/view/View;)V", "switchSceneTip", "g", "getSwitchSceneTipTv", "setSwitchSceneTipTv", "switchSceneTipTv", "Landroid/view/ViewGroup;", "h", "Landroid/view/ViewGroup;", "getSwitchClickLayout", "()Landroid/view/ViewGroup;", "setSwitchClickLayout", "(Landroid/view/ViewGroup;)V", "switchClickLayout", "Lcom/tencent/mm/api/SmileyPanel;", "i", "Lcom/tencent/mm/api/SmileyPanel;", "getSmileyPanel", "()Lcom/tencent/mm/api/SmileyPanel;", "setSmileyPanel", "(Lcom/tencent/mm/api/SmileyPanel;)V", "smileyPanel", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "m", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getSmileyBtn", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "setSmileyBtn", "(Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "smileyBtn", "Landroid/widget/FrameLayout;", "n", "Landroid/widget/FrameLayout;", "getImageBtn", "()Landroid/widget/FrameLayout;", "setImageBtn", "(Landroid/widget/FrameLayout;)V", "imageBtn", "o", "getImageBtnRedDot", "setImageBtnRedDot", "imageBtnRedDot", "p", "getMentionBtn", "setMentionBtn", "mentionBtn", "Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;", "q", "Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;", "getEditText", "()Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;", "setEditText", "(Lcom/tencent/mm/plugin/finder/view/FinderCommentEditText;)V", "editText", "r", "Landroid/widget/LinearLayout;", "getPostContentContainer", "()Landroid/widget/LinearLayout;", "setPostContentContainer", "(Landroid/widget/LinearLayout;)V", "postContentContainer", "s", "getPostContentEmoji", "setPostContentEmoji", "postContentEmoji", "t", "getPostContentImage", "setPostContentImage", "postContentImage", "u", "getSelectedImageView", "setSelectedImageView", "selectedImageView", "Lcom/tencent/mm/emoji/view/EmojiStatusView;", BaseSwitches.V, "Lcom/tencent/mm/emoji/view/EmojiStatusView;", "getSelectedEmojiView", "()Lcom/tencent/mm/emoji/view/EmojiStatusView;", "setSelectedEmojiView", "(Lcom/tencent/mm/emoji/view/EmojiStatusView;)V", "selectedEmojiView", "w", "getCommentContentClose", "setCommentContentClose", "commentContentClose", "x", "getReplyBtn", "setReplyBtn", "replyBtn", "y", "getSecondaryReplyBtn", "setSecondaryReplyBtn", "secondaryReplyBtn", "z", "getSecondarySmileyBtn", "setSecondarySmileyBtn", "secondarySmileyBtn", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getSecondaryImageBtn", "setSecondaryImageBtn", "secondaryImageBtn", "B", "getSecondaryImageBtnRedDot", "setSecondaryImageBtnRedDot", "secondaryImageBtnRedDot", "C", "getCommentEditTextLayout", "setCommentEditTextLayout", "commentEditTextLayout", "D", "getCommentDisableLayout", "setCommentDisableLayout", "commentDisableLayout", ExifInterface.LONGITUDE_EAST, "getCommentEnableLayout", "setCommentEnableLayout", "commentEnableLayout", "F", "getCommentEditTextContainer", "setCommentEditTextContainer", "commentEditTextContainer", "Lcom/tencent/mm/plugin/finder/view/emoji/FinderEmojiPickView;", "G", "Lcom/tencent/mm/plugin/finder/view/emoji/FinderEmojiPickView;", "getQuickPickEmoji", "()Lcom/tencent/mm/plugin/finder/view/emoji/FinderEmojiPickView;", "setQuickPickEmoji", "(Lcom/tencent/mm/plugin/finder/view/emoji/FinderEmojiPickView;)V", "quickPickEmoji", "H", "getSmileyContainer", "setSmileyContainer", "smileyContainer", "I", "getLastWordCountTv", "setLastWordCountTv", "lastWordCountTv", "J", "getLastWordContainer", "setLastWordContainer", "lastWordContainer", "K", "getCommentTextLimit", "()I", "setCommentTextLimit", "(I)V", "commentTextLimit", "L", "getCommentTextLineLimit", "setCommentTextLineLimit", "commentTextLineLimit", "M", "getCommentTextLimitStart", "setCommentTextLimitStart", "commentTextLimitStart", "N", "getCommentSource", "setCommentSource", "commentSource", "P", "getEditMaxHeight", "setEditMaxHeight", "editMaxHeight", "", "value", "Q", "setSmileyPanelHeight", "(F)V", "smileyPanelHeight", ExifInterface.GPS_DIRECTION_TRUE, "setSwitchSceneTipHeight", "switchSceneTipHeight", "U", "Z", "isShowKeyboard", "()Z", "setShowKeyboard", "(Z)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "isFrozen", "setFrozen", ExifInterface.LONGITUDE_WEST, "isHideFooterAtModeDefault", "setHideFooterAtModeDefault", "Lcom/tencent/mm/plugin/finder/view/z4;", "p0", "Lcom/tencent/mm/plugin/finder/view/z4;", "getModeChangeCallback", "()Lcom/tencent/mm/plugin/finder/view/z4;", "setModeChangeCallback", "(Lcom/tencent/mm/plugin/finder/view/z4;)V", "modeChangeCallback", "Lkotlin/Function0;", "x0", "Ldi5/a;", "getBackClickListener", "()Ldi5/a;", "setBackClickListener", "(Ldi5/a;)V", "backClickListener", "y0", "getSwitchSceneListener", "setSwitchSceneListener", "switchSceneListener", "l1", "getReplyBtnWidth", "setReplyBtnWidth", "replyBtnWidth", "p1", "getSendBtnVisible", "setSendBtnVisible", "sendBtnVisible", "Lcom/tencent/mm/plugin/finder/view/j7;", "q1", "Lcom/tencent/mm/plugin/finder/view/j7;", "getPostContent", "()Lcom/tencent/mm/plugin/finder/view/j7;", "setPostContent", "(Lcom/tencent/mm/plugin/finder/view/j7;)V", "postContent", "r1", "getMentionExtFlag", "setMentionExtFlag", "mentionExtFlag", "s1", "getFromMention", "setFromMention", "fromMention", "", "t1", "getMentionId", "()J", "setMentionId", "(J)V", "mentionId", "u1", "getScene", "setScene", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "v1", "getBanSwitchScene", "setBanSwitchScene", "banSwitchScene", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "x1", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "getFeedObj", "()Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "setFeedObj", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "feedObj", "y1", "getFooterMode", "setFooterMode", "footerMode", "B1", "Ljava/lang/String;", "getLastFromName", "()Ljava/lang/String;", "setLastFromName", "(Ljava/lang/String;)V", "lastFromName", "C1", "getLastActionStrID", "setLastActionStrID", "lastActionStrID", "D1", "getLastToName", "setLastToName", "lastToName", "E1", "Ljava/lang/Object;", "getLastTag", "()Ljava/lang/Object;", "setLastTag", "(Ljava/lang/Object;)V", "lastTag", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderCommentFooter extends LinearLayout implements com.tencent.mm.ui.tools.w3, r75.a0 {
    public static final /* synthetic */ int G1 = 0;

    /* renamed from: A */
    public FrameLayout secondaryImageBtn;
    public Animator A1;

    /* renamed from: B, reason: from kotlin metadata */
    public ImageView secondaryImageBtnRedDot;

    /* renamed from: B1, reason: from kotlin metadata */
    public String lastFromName;

    /* renamed from: C, reason: from kotlin metadata */
    public View commentEditTextLayout;

    /* renamed from: C1, reason: from kotlin metadata */
    public int lastActionStrID;

    /* renamed from: D, reason: from kotlin metadata */
    public View commentDisableLayout;

    /* renamed from: D1, reason: from kotlin metadata */
    public String lastToName;

    /* renamed from: E */
    public View commentEnableLayout;

    /* renamed from: E1, reason: from kotlin metadata */
    public Object lastTag;

    /* renamed from: F, reason: from kotlin metadata */
    public ViewGroup commentEditTextContainer;
    public Animator F1;

    /* renamed from: G, reason: from kotlin metadata */
    public FinderEmojiPickView quickPickEmoji;

    /* renamed from: H, reason: from kotlin metadata */
    public FrameLayout smileyContainer;

    /* renamed from: I, reason: from kotlin metadata */
    public TextView lastWordCountTv;

    /* renamed from: J, reason: from kotlin metadata */
    public ViewGroup lastWordContainer;

    /* renamed from: K, reason: from kotlin metadata */
    public int commentTextLimit;

    /* renamed from: L, reason: from kotlin metadata */
    public int commentTextLineLimit;

    /* renamed from: M, reason: from kotlin metadata */
    public int commentTextLimitStart;

    /* renamed from: N, reason: from kotlin metadata */
    public int commentSource;

    /* renamed from: P, reason: from kotlin metadata */
    public int editMaxHeight;

    /* renamed from: Q, reason: from kotlin metadata */
    public float smileyPanelHeight;
    public float R;
    public final float S;

    /* renamed from: T */
    public float switchSceneTipHeight;

    /* renamed from: U, reason: from kotlin metadata */
    public boolean isShowKeyboard;

    /* renamed from: V */
    public boolean isFrozen;

    /* renamed from: W */
    public boolean isHideFooterAtModeDefault;

    /* renamed from: d, reason: from kotlin metadata */
    public ImageView switchSceneAvatar;

    /* renamed from: e, reason: from kotlin metadata */
    public TextView switchSceneName;

    /* renamed from: f, reason: from kotlin metadata */
    public View switchSceneTip;

    /* renamed from: g, reason: from kotlin metadata */
    public TextView switchSceneTipTv;

    /* renamed from: h, reason: from kotlin metadata */
    public ViewGroup switchClickLayout;

    /* renamed from: i, reason: from kotlin metadata */
    public SmileyPanel smileyPanel;

    /* renamed from: l1, reason: from kotlin metadata */
    public int replyBtnWidth;

    /* renamed from: m, reason: from kotlin metadata */
    public WeImageView smileyBtn;

    /* renamed from: n, reason: from kotlin metadata */
    public FrameLayout imageBtn;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView imageBtnRedDot;

    /* renamed from: p, reason: from kotlin metadata */
    public ImageView mentionBtn;

    /* renamed from: p0, reason: from kotlin metadata */
    public z4 modeChangeCallback;

    /* renamed from: p1, reason: from kotlin metadata */
    public boolean sendBtnVisible;

    /* renamed from: q, reason: from kotlin metadata */
    public FinderCommentEditText editText;

    /* renamed from: q1, reason: from kotlin metadata */
    public j7 postContent;

    /* renamed from: r, reason: from kotlin metadata */
    public LinearLayout postContentContainer;

    /* renamed from: r1, reason: from kotlin metadata */
    public int mentionExtFlag;

    /* renamed from: s, reason: from kotlin metadata */
    public ViewGroup postContentEmoji;

    /* renamed from: s1, reason: from kotlin metadata */
    public boolean fromMention;

    /* renamed from: t, reason: from kotlin metadata */
    public ViewGroup postContentImage;

    /* renamed from: t1, reason: from kotlin metadata */
    public long mentionId;

    /* renamed from: u, reason: from kotlin metadata */
    public ImageView selectedImageView;

    /* renamed from: u1, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: v */
    public EmojiStatusView selectedEmojiView;

    /* renamed from: v1, reason: from kotlin metadata */
    public boolean banSwitchScene;

    /* renamed from: w, reason: from kotlin metadata */
    public View commentContentClose;

    /* renamed from: w1 */
    public final io2.d f123180w1;

    /* renamed from: x, reason: from kotlin metadata */
    public TextView replyBtn;

    /* renamed from: x0, reason: from kotlin metadata */
    public di5.a backClickListener;

    /* renamed from: x1, reason: from kotlin metadata */
    public FinderItem feedObj;

    /* renamed from: y, reason: from kotlin metadata */
    public TextView secondaryReplyBtn;

    /* renamed from: y0, reason: from kotlin metadata */
    public di5.a switchSceneListener;

    /* renamed from: y1, reason: from kotlin metadata */
    public int footerMode;

    /* renamed from: z, reason: from kotlin metadata */
    public ImageView secondarySmileyBtn;

    /* renamed from: z1 */
    public final r5 f123188z1;

    static {
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_REPORT_LAST_TIME_REPORT_DYNACFG_VER_LONG;
    }

    public FinderCommentFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.commentTextLineLimit = 10;
        this.commentSource = 1;
        this.smileyPanelHeight = com.tencent.mm.sdk.platformtools.d2.a(getContext());
        this.R = com.tencent.mm.sdk.platformtools.d2.a(getContext());
        this.S = is4.a.b(getContext(), 44);
        getContext();
        this.replyBtnWidth = (int) (((com.tencent.mm.ui.lk.e(getContext(), R.dimen.dj) * 1.0f) * js4.e.g()) / 400);
        this.postContent = new j7(null, null, 0, 7, null);
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
        this.f123180w1 = new io2.d();
        this.f123188z1 = new r5(this);
        this.lastFromName = "";
        this.lastActionStrID = R.string.d7p;
        this.lastToName = "";
    }

    public static final void A(boolean z16, FinderCommentFooter finderCommentFooter, View view) {
        if (!z16) {
            view.setPadding(0, 0, 0, 0);
            return;
        }
        finderCommentFooter.getContext();
        int width = (int) ((((finderCommentFooter.getSwitchSceneAvatar().getWidth() * 0.04f) * 1.0f) * js4.e.g()) / 400);
        view.setPadding(width, width, width, width);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void H(com.tencent.mm.plugin.finder.view.FinderCommentFooter r3, int r4, com.tencent.mm.api.IEmojiInfo r5, java.lang.String r6, boolean r7, int r8, java.lang.Object r9) {
        /*
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto L6
            r5 = r0
        L6:
            r9 = r8 & 4
            if (r9 == 0) goto Lb
            r6 = r0
        Lb:
            r8 = r8 & 8
            r9 = 1
            if (r8 == 0) goto L11
            r7 = r9
        L11:
            com.tencent.mm.plugin.finder.view.j7 r8 = r3.postContent
            int r0 = r8.f124425c
            r1 = 0
            if (r0 == r4) goto L1a
            r0 = r9
            goto L1b
        L1a:
            r0 = r1
        L1b:
            r8.f124425c = r4
            if (r4 == r9) goto L40
            r2 = 2
            if (r4 == r2) goto L23
            goto L49
        L23:
            java.lang.String r4 = r8.f124424b
            boolean r4 = kotlin.jvm.internal.o.b(r4, r6)
            if (r4 != 0) goto L49
            java.lang.String r4 = r8.f124424b
            if (r4 == 0) goto L35
            int r4 = r4.length()
            if (r4 != 0) goto L36
        L35:
            r1 = r9
        L36:
            if (r1 != 0) goto L4a
            if (r7 == 0) goto L4a
            java.lang.String r4 = r8.f124424b
            com.tencent.mm.vfs.w6.h(r4)
            goto L4a
        L40:
            com.tencent.mm.api.IEmojiInfo r4 = r8.f124423a
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 != 0) goto L49
            goto L4a
        L49:
            r9 = r0
        L4a:
            r8.f124423a = r5
            r8.f124424b = r6
            if (r9 == 0) goto L5e
            r3.B()
            com.tencent.mm.plugin.finder.view.FinderCommentEditText r4 = r3.getEditText()
            android.text.Editable r4 = r4.getText()
            r3.p(r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderCommentFooter.H(com.tencent.mm.plugin.finder.view.FinderCommentFooter, int, com.tencent.mm.api.IEmojiInfo, java.lang.String, boolean, int, java.lang.Object):void");
    }

    public static final void a(FinderCommentFooter finderCommentFooter) {
        finderCommentFooter.getEditText().post(new h5(finderCommentFooter));
    }

    public static final void b(FinderCommentFooter finderCommentFooter, View view, int i16, di5.l lVar) {
        finderCommentFooter.getClass();
        ImageView imageView = (ImageView) view.findViewById(R.id.h5n);
        TextView textView = (TextView) view.findViewById(R.id.obc);
        TextView textView2 = (TextView) view.findViewById(R.id.cu2);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.m3v);
        if (finderCommentFooter.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String == i16) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = finderCommentFooter.getContext();
        FinderItem finderItem = finderCommentFooter.feedObj;
        String strT = j42.i0.t(finderItem != null ? finderItem.getFeedObject() : null, i16);
        ((w90.e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strT));
        FinderItem finderItem2 = finderCommentFooter.feedObj;
        String strU = j42.i0.u(finderItem2 != null ? finderItem2.getFeedObject() : null, i16);
        if (i16 == 1) {
            b32.s1 s1VarB = b32.h.f11556a.b(strU);
            String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : "";
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(avatarUrl, null, 2, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            textView.setText(R.string.f67);
        } else {
            x05.a.a(imageView, nt0.w1.s());
            textView.setText(R.string.f68);
        }
        view.setOnClickListener(new x5(lVar, i16));
    }

    public static final void c(FinderCommentFooter finderCommentFooter) {
        finderCommentFooter.getClass();
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("FinderCommentPostImage");
        if (finderCommentFooter.isFrozen) {
            return;
        }
        finderCommentFooter.isFrozen = true;
        Intent intent = new Intent();
        intent.putExtra("album_from_finder_add_media", true);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = finderCommentFooter.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.we(context, intent, 1, 1, 502);
    }

    public static final void d(FinderCommentFooter finderCommentFooter) throws Resources.NotFoundException {
        di5.a aVar = finderCommentFooter.switchSceneListener;
        if (aVar != null) {
            aVar.invoke();
        }
        finderCommentFooter.setScene(finderCommentFooter.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String == 2 ? 1 : 2);
        finderCommentFooter.x(false, true);
    }

    public static final void e(FinderCommentFooter finderCommentFooter, boolean z16) throws Resources.NotFoundException {
        boolean z17 = finderCommentFooter.isFrozen;
        if (z17) {
            return;
        }
        if (z16) {
            boolean z18 = finderCommentFooter.footerMode != 2;
            if (!z17) {
                finderCommentFooter.getSmileyPanel().setVisibility(0);
                finderCommentFooter.getQuickPickEmoji().setVisibility(4);
                finderCommentFooter.setSmileyIcon(false);
                finderCommentFooter.getSmileyBtn().setTag(Boolean.TRUE);
                if (z18) {
                    y6 y6Var = new y6(finderCommentFooter);
                    if (finderCommentFooter.getSmileyPanel().getHeight() <= 0.0f) {
                        finderCommentFooter.getSmileyPanel().addOnLayoutChangeListener(new x6(finderCommentFooter, y6Var));
                    } else {
                        y6Var.invoke();
                    }
                } else {
                    finderCommentFooter.getSmileyPanel().setAlpha(0.0f);
                    finderCommentFooter.getSmileyPanel().animate().alpha(1.0f).setDuration(220L).setListener(null).start();
                }
            }
            finderCommentFooter.setFooterMode(1);
            Context context = finderCommentFooter.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) context).hideVKB();
            finderCommentFooter.q(finderCommentFooter.isShowKeyboard);
        } else {
            finderCommentFooter.setFooterMode(2);
            finderCommentFooter.v(false);
            finderCommentFooter.getEditText().setShowSoftInputOnFocus(true);
            finderCommentFooter.getEditText().requestFocus();
            Context context2 = finderCommentFooter.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) context2).showVKB();
        }
        finderCommentFooter.setSmileyIcon(z16);
    }

    private final String getSelfNickname() {
        FinderItem finderItem = this.feedObj;
        return j42.i0.t(finderItem != null ? finderItem.getFeedObject() : null, this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String);
    }

    private final String getSelfUsername() {
        FinderItem finderItem = this.feedObj;
        return j42.i0.u(finderItem != null ? finderItem.getFeedObject() : null, this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0303  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(com.tencent.mm.plugin.finder.view.FinderCommentFooter r17, java.lang.String r18, int r19, java.lang.String r20, java.lang.Object r21, boolean r22, boolean r23, boolean r24, boolean r25, int r26, java.lang.Object r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 841
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderCommentFooter.k(com.tencent.mm.plugin.finder.view.FinderCommentFooter, java.lang.String, int, java.lang.String, java.lang.Object, boolean, boolean, boolean, boolean, int, java.lang.Object):void");
    }

    public final void setSmileyIcon(boolean z16) {
        if (z16) {
            getSmileyBtn().s(R.raw.icons_outlined_keyboard, R.color.FG_0);
            getSmileyBtn().setContentDescription(getSmileyBtn().getContext().getString(R.string.axm));
        } else {
            getSmileyBtn().s(R.raw.icons_outlined_emoji, R.color.FG_0);
            getSmileyBtn().setContentDescription(getSmileyBtn().getContext().getString(R.string.axk));
        }
    }

    private final void setSmileyPanelHeight(float f16) {
        this.smileyPanelHeight = f16;
        eo2.a.f222481b = f16 + is4.a.b(getContext(), 136) + this.switchSceneTipHeight;
    }

    public final void setSwitchSceneTipHeight(float f16) {
        if (this.switchSceneTipHeight == f16) {
            return;
        }
        this.switchSceneTipHeight = f16;
        eo2.a.f222481b = f16 + is4.a.b(getContext(), 136) + this.smileyPanelHeight;
    }

    public static /* synthetic */ void y(FinderCommentFooter finderCommentFooter, boolean z16, boolean z17, int i16, Object obj) throws Resources.NotFoundException {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        finderCommentFooter.x(z16, z17);
    }

    public static final void z(boolean z16, FinderCommentFooter finderCommentFooter, ImageView imageView) {
        if (z16) {
            x05.a.a(imageView, nt0.w1.s());
            return;
        }
        b32.s1 s1VarB = b32.h.f11556a.b(finderCommentFooter.getSelfUsername());
        String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : "";
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.a().c(new oe2.w(avatarUrl, null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
    }

    public final void B() {
        if (this.postContent.f124425c != 0) {
            getEditText().setPadding(getEditText().getPaddingLeft(), getEditText().getPaddingRight(), getEditText().getPaddingBottom(), (int) getContext().getResources().getDimension(R.dimen.bl));
            getEditText().setMinimumHeight(0);
            getEditText().setMinHeight(0);
            getPostContentContainer().setVisibility(0);
            int i16 = this.postContent.f124425c;
            if (i16 == 0) {
                getPostContentContainer().setVisibility(8);
                getSelectedEmojiView().setEmojiInfo(null);
                getSelectedImageView().setImageDrawable(null);
            } else if (i16 == 1) {
                getPostContentContainer().setVisibility(0);
                getPostContentEmoji().setVisibility(0);
                getPostContentImage().setVisibility(8);
                getSelectedEmojiView().setEmojiInfo(this.postContent.f124423a);
            } else if (i16 == 2) {
                getPostContentContainer().setVisibility(0);
                getPostContentImage().setVisibility(0);
                getPostContentEmoji().setVisibility(8);
                oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                ((gj0.b) m1Var.a(new oe2.z3(this.postContent.f124424b, f40.f119622f))).c(getSelectedImageView());
            }
        } else {
            getEditText().setPadding(getEditText().getPaddingLeft(), getEditText().getPaddingRight(), getEditText().getPaddingBottom(), (int) getContext().getResources().getDimension(R.dimen.dv));
            getEditText().setMinimumHeight(is4.a.h(getContext(), R.dimen.db));
            getPostContentContainer().setVisibility(8);
        }
        h();
    }

    public final void C(boolean z16) throws Resources.NotFoundException {
        FinderObject feedObject;
        zd2 object_extend;
        FinderItem finderItem = this.feedObj;
        if ((((finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null) ? 0L : object_extend.getLong(30)) & 4) > 0) {
            View commentDisableLayout = getCommentDisableLayout();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(commentDisableLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            commentDisableLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(commentDisableLayout, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View commentEnableLayout = getCommentEnableLayout();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(commentEnableLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            commentEnableLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(commentEnableLayout, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View commentEnableLayout2 = getCommentEnableLayout();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(commentEnableLayout2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        commentEnableLayout2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(commentEnableLayout2, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View commentDisableLayout2 = getCommentDisableLayout();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(commentDisableLayout2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        commentDisableLayout2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(commentDisableLayout2, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View switchSceneTip = getSwitchSceneTip();
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(switchSceneTip, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        switchSceneTip.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setSwitchSceneTipHeight(0.0f);
        y(this, z16, false, 2, null);
        if (i()) {
            View viewFindViewById = getSwitchClickLayout().findViewById(R.id.c7y);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (a20.f118939a.Y0() > 0 || ((Boolean) ((q32.a) ((oh5.n) a20.Q0).getValue()).p()).booleanValue()) {
                View switchSceneTip2 = getSwitchSceneTip();
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(switchSceneTip2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                switchSceneTip2.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(switchSceneTip2, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                setSwitchSceneTipHeight(getContext().getResources().getDimension(R.dimen.df));
                getSwitchSceneTip().post(new c7(this));
            }
            getSwitchClickLayout().setOnClickListener(new g7(this));
        } else {
            getSwitchClickLayout().setOnClickListener(h7.f124303d);
            View viewFindViewById2 = getSwitchClickLayout().findViewById(R.id.c7y);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "refreshSwitchSceneView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderCommentEditText editText = getEditText();
        int dimension = (int) editText.getContext().getResources().getDimension(R.dimen.dv);
        editText.setPadding(dimension, dimension, dimension, dimension);
    }

    public final void D(long j16, long j17) {
        j7 j7Var;
        String str;
        Boolean boolValueOf;
        j7 j7Var2;
        String str2;
        j7 j7Var3;
        j7 j7Var4;
        String str3;
        com.tencent.mm.plugin.finder.feed.u2 u2VarLd = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ld();
        com.tencent.mm.plugin.finder.feed.s2 s2Var = u2VarLd.f103282b;
        int length = 0;
        if (s2Var != null && j16 == s2Var.f103104a) {
            if (s2Var != null && j17 == s2Var.f103105b) {
                a20 a20Var = a20.f118939a;
                if (((Boolean) ((o32.g) ((oh5.n) a20.Na).getValue()).p()).booleanValue()) {
                    com.tencent.mm.plugin.finder.feed.s2 s2Var2 = u2VarLd.f103282b;
                    if (s2Var2 == null || (j7Var4 = s2Var2.f103107d) == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf((j7Var4.f124425c != 2 || (str3 = j7Var4.f124424b) == null) ? false : !com.tencent.mm.vfs.w6.k(str3));
                    }
                    FinderCommentEditText editText = getEditText();
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Context context = getContext();
                    com.tencent.mm.plugin.finder.feed.s2 s2Var3 = u2VarLd.f103282b;
                    String str4 = s2Var3 != null ? s2Var3.f103106c : null;
                    ((w90.e) xVar).getClass();
                    editText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str4));
                    Object[] objArr = new Object[3];
                    objArr[0] = boolValueOf;
                    com.tencent.mm.plugin.finder.feed.s2 s2Var4 = u2VarLd.f103282b;
                    objArr[1] = Integer.valueOf((s2Var4 == null || (j7Var3 = s2Var4.f103107d) == null) ? 0 : j7Var3.f124425c);
                    com.tencent.mm.plugin.finder.feed.s2 s2Var5 = u2VarLd.f103282b;
                    if (s2Var5 != null && (str2 = s2Var5.f103106c) != null) {
                        length = str2.length();
                    }
                    objArr[2] = Integer.valueOf(length);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "restore commentEdit fileNotExist:%b contentType:%d textLength %d", objArr);
                    if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE)) {
                        com.tencent.mm.plugin.finder.feed.s2 s2Var6 = u2VarLd.f103282b;
                        if (s2Var6 == null || (j7Var2 = s2Var6.f103107d) == null) {
                            j7Var2 = new j7(null, null, 0, 7, null);
                        }
                        this.postContent = j7Var2;
                        B();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (s2Var != null && (j7Var = s2Var.f103107d) != null && (str = j7Var.f124424b) != null) {
            com.tencent.mm.vfs.w6.h(str);
        }
        u2VarLd.f103282b = null;
    }

    public final void E() {
        this.commentTextLimit = ((Number) a20.f118939a.o().p()).intValue() * 2;
        this.commentTextLineLimit = ((Number) ((o32.g) ((oh5.n) a20.f119254v0).getValue()).p()).intValue();
        int i16 = (this.commentTextLimit / 20) / 2;
        if (i16 < 3) {
            i16 = 3;
        }
        if (i16 > 50) {
            i16 = 50;
        }
        this.commentTextLimitStart = i16;
    }

    public final void F(long j16, long j17) {
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.Na).getValue()).p()).booleanValue()) {
            com.tencent.mm.plugin.finder.feed.u2 u2VarLd = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ld();
            com.tencent.mm.plugin.finder.feed.s2 s2Var = new com.tencent.mm.plugin.finder.feed.s2(j16, j17);
            s2Var.f103106c = getEditText().getText().toString();
            j7 j7Var = this.postContent;
            j7 j7Var2 = new j7(j7Var.f124423a, j7Var.f124424b, j7Var.f124425c);
            s2Var.f103107d = j7Var2;
            u2VarLd.f103282b = s2Var;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(j7Var2.f124425c);
            String str = s2Var.f103106c;
            objArr[1] = Integer.valueOf(str != null ? str.length() : 0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "save commentEdit contentType:%d textLength %d", objArr);
        }
    }

    public final void G(boolean z16) {
        MMFragmentActivity mMFragmentActivity;
        if (this.isFrozen) {
            return;
        }
        if (this.isShowKeyboard && z16) {
            return;
        }
        if (!z16) {
            Context context = getContext();
            mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            if (mMFragmentActivity != null) {
                mMFragmentActivity.hideVKB();
                return;
            }
            return;
        }
        getEditText().requestFocus();
        Context context2 = getContext();
        mMFragmentActivity = context2 instanceof MMFragmentActivity ? (MMFragmentActivity) context2 : null;
        if (mMFragmentActivity != null) {
            mMFragmentActivity.showVKB();
        }
    }

    public final di5.a getBackClickListener() {
        return this.backClickListener;
    }

    public final boolean getBanSwitchScene() {
        return this.banSwitchScene;
    }

    public final View getCommentContentClose() {
        View view = this.commentContentClose;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("commentContentClose");
        throw null;
    }

    public final View getCommentDisableLayout() {
        View view = this.commentDisableLayout;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("commentDisableLayout");
        throw null;
    }

    public final ViewGroup getCommentEditTextContainer() {
        return this.commentEditTextContainer;
    }

    public final View getCommentEditTextLayout() {
        View view = this.commentEditTextLayout;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("commentEditTextLayout");
        throw null;
    }

    public final View getCommentEnableLayout() {
        View view = this.commentEnableLayout;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("commentEnableLayout");
        throw null;
    }

    public final int getCommentSource() {
        return this.commentSource;
    }

    public final int getCommentTextLimit() {
        return this.commentTextLimit;
    }

    public final int getCommentTextLimitStart() {
        return this.commentTextLimitStart;
    }

    public final int getCommentTextLineLimit() {
        return this.commentTextLineLimit;
    }

    public final int getEditMaxHeight() {
        return this.editMaxHeight;
    }

    public final FinderCommentEditText getEditText() {
        FinderCommentEditText finderCommentEditText = this.editText;
        if (finderCommentEditText != null) {
            return finderCommentEditText;
        }
        kotlin.jvm.internal.o.o("editText");
        throw null;
    }

    public final FinderItem getFeedObj() {
        return this.feedObj;
    }

    public final int getFooterMode() {
        return this.footerMode;
    }

    public final boolean getFromMention() {
        return this.fromMention;
    }

    public final FrameLayout getImageBtn() {
        FrameLayout frameLayout = this.imageBtn;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("imageBtn");
        throw null;
    }

    public final ImageView getImageBtnRedDot() {
        ImageView imageView = this.imageBtnRedDot;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("imageBtnRedDot");
        throw null;
    }

    public final int getLastActionStrID() {
        return this.lastActionStrID;
    }

    public final String getLastFromName() {
        return this.lastFromName;
    }

    public final Object getLastTag() {
        return this.lastTag;
    }

    public final String getLastToName() {
        return this.lastToName;
    }

    public final ViewGroup getLastWordContainer() {
        ViewGroup viewGroup = this.lastWordContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("lastWordContainer");
        throw null;
    }

    public final TextView getLastWordCountTv() {
        TextView textView = this.lastWordCountTv;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("lastWordCountTv");
        throw null;
    }

    public final ImageView getMentionBtn() {
        ImageView imageView = this.mentionBtn;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("mentionBtn");
        throw null;
    }

    public final int getMentionExtFlag() {
        return this.mentionExtFlag;
    }

    public final long getMentionId() {
        return this.mentionId;
    }

    public final List<k04> getMentionListWhenReply() {
        return this.f123180w1.f271713b;
    }

    public final z4 getModeChangeCallback() {
        return this.modeChangeCallback;
    }

    public final j7 getPostContent() {
        return this.postContent;
    }

    public final LinearLayout getPostContentContainer() {
        LinearLayout linearLayout = this.postContentContainer;
        if (linearLayout != null) {
            return linearLayout;
        }
        kotlin.jvm.internal.o.o("postContentContainer");
        throw null;
    }

    public final ViewGroup getPostContentEmoji() {
        ViewGroup viewGroup = this.postContentEmoji;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("postContentEmoji");
        throw null;
    }

    public final ViewGroup getPostContentImage() {
        ViewGroup viewGroup = this.postContentImage;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("postContentImage");
        throw null;
    }

    public final FinderEmojiPickView getQuickPickEmoji() {
        FinderEmojiPickView finderEmojiPickView = this.quickPickEmoji;
        if (finderEmojiPickView != null) {
            return finderEmojiPickView;
        }
        kotlin.jvm.internal.o.o("quickPickEmoji");
        throw null;
    }

    public final TextView getReplyBtn() {
        TextView textView = this.replyBtn;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("replyBtn");
        throw null;
    }

    public final int getReplyBtnWidth() {
        return this.replyBtnWidth;
    }

    /* renamed from: getScene, reason: from getter */
    public final int getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
    }

    public final FrameLayout getSecondaryImageBtn() {
        FrameLayout frameLayout = this.secondaryImageBtn;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("secondaryImageBtn");
        throw null;
    }

    public final ImageView getSecondaryImageBtnRedDot() {
        ImageView imageView = this.secondaryImageBtnRedDot;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("secondaryImageBtnRedDot");
        throw null;
    }

    public final TextView getSecondaryReplyBtn() {
        TextView textView = this.secondaryReplyBtn;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("secondaryReplyBtn");
        throw null;
    }

    public final ImageView getSecondarySmileyBtn() {
        ImageView imageView = this.secondarySmileyBtn;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("secondarySmileyBtn");
        throw null;
    }

    public final EmojiStatusView getSelectedEmojiView() {
        EmojiStatusView emojiStatusView = this.selectedEmojiView;
        if (emojiStatusView != null) {
            return emojiStatusView;
        }
        kotlin.jvm.internal.o.o("selectedEmojiView");
        throw null;
    }

    public final ImageView getSelectedImageView() {
        ImageView imageView = this.selectedImageView;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("selectedImageView");
        throw null;
    }

    public final boolean getSendBtnVisible() {
        return this.sendBtnVisible;
    }

    public final WeImageView getSmileyBtn() {
        WeImageView weImageView = this.smileyBtn;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("smileyBtn");
        throw null;
    }

    public final FrameLayout getSmileyContainer() {
        FrameLayout frameLayout = this.smileyContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("smileyContainer");
        throw null;
    }

    public final SmileyPanel getSmileyPanel() {
        SmileyPanel smileyPanel = this.smileyPanel;
        if (smileyPanel != null) {
            return smileyPanel;
        }
        kotlin.jvm.internal.o.o("smileyPanel");
        throw null;
    }

    public final ViewGroup getSwitchClickLayout() {
        ViewGroup viewGroup = this.switchClickLayout;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("switchClickLayout");
        throw null;
    }

    public final ImageView getSwitchSceneAvatar() {
        ImageView imageView = this.switchSceneAvatar;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("switchSceneAvatar");
        throw null;
    }

    public final di5.a getSwitchSceneListener() {
        return this.switchSceneListener;
    }

    public final TextView getSwitchSceneName() {
        TextView textView = this.switchSceneName;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("switchSceneName");
        throw null;
    }

    public final View getSwitchSceneTip() {
        View view = this.switchSceneTip;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("switchSceneTip");
        throw null;
    }

    public final TextView getSwitchSceneTipTv() {
        TextView textView = this.switchSceneTipTv;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("switchSceneTipTv");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            r6 = this;
            int r0 = r6.getHeight()
            if (r0 <= 0) goto Lbb
            int r0 = r6.editMaxHeight
            if (r0 <= 0) goto Lbb
            com.tencent.mm.plugin.finder.view.FinderCommentEditText r0 = r6.getEditText()
            int r1 = r6.editMaxHeight
            float r2 = r6.S
            int r2 = (int) r2
            int r1 = r1 - r2
            com.tencent.mm.plugin.finder.view.FinderCommentEditText r2 = r6.getEditText()
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            r4 = 0
            if (r3 == 0) goto L24
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            goto L25
        L24:
            r2 = r4
        L25:
            r3 = 0
            if (r2 == 0) goto L2b
            int r2 = r2.topMargin
            goto L2c
        L2b:
            r2 = r3
        L2c:
            int r1 = r1 - r2
            com.tencent.mm.plugin.finder.view.FinderCommentEditText r2 = r6.getEditText()
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r5 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L3c
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            goto L3d
        L3c:
            r2 = r4
        L3d:
            if (r2 == 0) goto L42
            int r2 = r2.bottomMargin
            goto L43
        L42:
            r2 = r3
        L43:
            int r1 = r1 - r2
            android.view.ViewGroup r2 = r6.commentEditTextContainer
            if (r2 == 0) goto L58
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r5 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L53
            r4 = r2
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
        L53:
            if (r4 == 0) goto L58
            int r2 = r4.topMargin
            goto L59
        L58:
            r2 = r3
        L59:
            int r1 = r1 - r2
            android.view.View r2 = r6.getCommentEnableLayout()
            int r2 = r2.getPaddingBottom()
            int r1 = r1 - r2
            android.view.View r2 = r6.getCommentEnableLayout()
            int r2 = r2.getPaddingTop()
            int r1 = r1 - r2
            android.view.View r2 = r6.getSwitchSceneTip()
            int r2 = r2.getVisibility()
            r4 = 8
            if (r2 != r4) goto L7a
            r2 = r3
            goto L82
        L7a:
            android.view.View r2 = r6.getSwitchSceneTip()
            int r2 = r2.getHeight()
        L82:
            int r1 = r1 - r2
            com.tencent.mm.plugin.finder.view.j7 r2 = r6.postContent
            int r2 = r2.f124425c
            if (r2 == 0) goto L8b
            r2 = 1
            goto L8c
        L8b:
            r2 = r3
        L8c:
            if (r2 == 0) goto L9e
            android.content.Context r2 = r6.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165489(0x7f070131, float:1.7945197E38)
            float r2 = r2.getDimension(r3)
            int r3 = (int) r2
        L9e:
            int r1 = r1 - r3
            android.content.Context r2 = r6.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165383(0x7f0700c7, float:1.7944982E38)
            float r2 = r2.getDimension(r3)
            int r2 = (int) r2
            int r1 = r1 - r2
            r0.setMaxHeight(r1)
            android.view.View r0 = r6.getSwitchSceneTip()
            r0.getVisibility()
            goto Lc3
        Lbb:
            com.tencent.mm.plugin.finder.view.FinderCommentEditText r0 = r6.getEditText()
            r1 = 4
            r0.setMaxLines(r1)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderCommentFooter.h():void");
    }

    public final boolean i() {
        if (((Number) a20.f118939a.j().p()).intValue() != 1) {
            return false;
        }
        FinderItem finderItem = this.feedObj;
        if (j42.i0.C(finderItem != null ? finderItem.getFeedObject() : null) || !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie()) {
            return false;
        }
        b32.g gVar = b32.h.f11556a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b32.s1 s1VarB = gVar.b(np2.c.e(context));
        return ((s1VarB != null ? s1VarB.P0() : false) || this.banSwitchScene) ? false : true;
    }

    public final void j(String replyText) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(replyText, "replyText");
        getReplyBtn().setText(replyText);
        float dimension = getContext().getResources().getDimension(R.dimen.dh);
        float dimension2 = getContext().getResources().getDimension(R.dimen.j4);
        float dimension3 = getContext().getResources().getDimension(R.dimen.dv);
        Rect rect = new Rect();
        getReplyBtn().setTextSize(0, dimension2);
        getReplyBtn().getPaint().getTextBounds(replyText, 0, replyText.length(), rect);
        float fWidth = rect.width();
        if (dimension - fWidth < dimension3) {
            dimension2 = Math.max(dimension2 * ((dimension - dimension3) / fWidth), getContext().getResources().getDimension(R.dimen.ja));
        }
        getReplyBtn().setTextSize(0, dimension2);
        getReplyBtn().getPaint().getTextBounds(replyText, 0, replyText.length(), rect);
        ViewGroup.LayoutParams layoutParams = getReplyBtn().getLayoutParams();
        getContext();
        layoutParams.width = (int) (((Math.max(rect.width() + dimension3, dimension) * 1.0f) * js4.e.g()) / 400);
        TextView replyBtn = getReplyBtn();
        getContext();
        replyBtn.setTextSize(0, ((dimension2 * 1.0f) * js4.e.g()) / 400);
        getReplyBtn().getWidth();
        rect.width();
    }

    public final void l(int i16, ld0 commentObj, boolean z16) {
        kotlin.jvm.internal.o.g(commentObj, "commentObj");
        if (z16) {
            String str = this.lastFromName;
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            k(this, str, R.string.d7o, s(dz0.pa.q4((dz0.pa) mVarC, commentObj.e1(), commentObj.W0(), false, 4, null)), commentObj, false, false, false, false, 240, null);
        } else {
            k(this, this.lastFromName, R.string.d7o, s(commentObj.W0()), commentObj, false, false, false, false, 240, null);
        }
        String string = getResources().getString(R.string.y0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        j(string);
        post(new k5(this));
    }

    public final void m(String fromName, String toName, Object obj) {
        kotlin.jvm.internal.o.g(fromName, "fromName");
        kotlin.jvm.internal.o.g(toName, "toName");
        k(this, this.lastFromName, R.string.d7o, toName, obj, false, false, false, false, 240, null);
        String string = getResources().getString(R.string.y0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        j(string);
    }

    public final void n(String fromName, String toName, Object obj) {
        kotlin.jvm.internal.o.g(fromName, "fromName");
        kotlin.jvm.internal.o.g(toName, "toName");
        FinderItem finderItem = this.feedObj;
        boolean z16 = false;
        if (finderItem != null && finderItem.isQAFeed()) {
            z16 = true;
        }
        if (z16) {
            k(this, this.lastFromName, R.string.ldc, "", obj, false, false, false, false, 240, null);
            String string = getResources().getString(R.string.y0);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            j(string);
            return;
        }
        k(this, this.lastFromName, R.string.d7p, "", obj, false, false, false, false, 224, null);
        String string2 = getResources().getString(R.string.ya);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        j(string2);
        getEditText().clearFocus();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) throws Resources.NotFoundException {
        boolean z17 = i16 > 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "onKeyboardHeightChanged isShow: " + z17 + " height:" + i16, null);
        q(i16 > 0);
        if (i16 > 0) {
            if (i16 != ((int) this.R)) {
                eo.w.m(getContext(), i16);
                this.R = i16;
            }
            float f16 = getQuickPickEmoji().getCanShowEmoji() ? this.R + this.S : this.R;
            if (!(this.smileyPanelHeight == f16)) {
                setSmileyPanelHeight(f16);
                getSmileyPanel().setLayoutParams(new FrameLayout.LayoutParams(-1, (int) this.smileyPanelHeight));
                h();
            }
        }
        if (this.isShowKeyboard != z17) {
            this.isShowKeyboard = z17;
            if (z17) {
                animate().setDuration(90L).translationY(0.0f).setListener(new s6(this)).start();
            } else {
                int i17 = this.footerMode;
                if (i17 == 2 || i17 == 0) {
                    if (!this.isFrozen && !this.fromMention) {
                        n("", "", null);
                    }
                    animate().setDuration(180L).translationY(this.isHideFooterAtModeDefault ? getHeight() : this.smileyPanelHeight).setListener(new t6(this)).start();
                }
            }
        }
        a20 a20Var = a20.f118939a;
        if (((Boolean) a20Var.A().p()).booleanValue()) {
            return;
        }
        if (!z17 || a20Var.Y0() <= 0 || !i()) {
            View switchSceneTip = getSwitchSceneTip();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(switchSceneTip, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            switchSceneTip.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(switchSceneTip, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            setSwitchSceneTipHeight(0.0f);
            return;
        }
        View switchSceneTip2 = getSwitchSceneTip();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(switchSceneTip2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        switchSceneTip2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(switchSceneTip2, "com/tencent/mm/plugin/finder/view/FinderCommentFooter", "onKeyboardHeightChanged", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setSwitchSceneTipHeight(getContext().getResources().getDimension(R.dimen.df));
        getSwitchSceneTip().post(new u6(this));
    }

    public final void o() {
        if (j42.a0.a(this.feedObj, this.fromMention, this.mentionExtFlag)) {
            SmileyPanel smileyPanel = getSmileyPanel();
            a20 a20Var = a20.f118939a;
            oh5.g gVar = a20.Aa;
            smileyPanel.p(true, ((Boolean) ((o32.g) ((oh5.n) gVar).getValue()).p()).booleanValue());
            getSmileyPanel().o(true, ((Boolean) ((o32.g) ((oh5.n) gVar).getValue()).p()).booleanValue());
            getSmileyPanel().setShowSearch(true);
            getSmileyPanel().setShowGame(false);
            getSmileyPanel().setShowStore(true);
            getSmileyPanel().setEntranceScene(109);
            getSmileyPanel().setSearchSource(4);
            getSmileyPanel().setCallback(this.f123188z1);
        } else {
            getSmileyPanel().p(false, false);
            getSmileyPanel().o(false, false);
            getSmileyPanel().setShowSearch(false);
            getSmileyPanel().setShowStore(false);
            getSmileyPanel().setCallback(null);
        }
        if (j42.a0.b(this.feedObj, this.fromMention, this.mentionExtFlag)) {
            getSecondaryImageBtn().setVisibility(0);
            getSecondarySmileyBtn().setVisibility(0);
            getSecondaryReplyBtn().setVisibility(0);
        } else {
            getImageBtn().setVisibility(8);
            getSecondaryImageBtn().setVisibility(8);
            getSecondarySmileyBtn().setVisibility(8);
            getSecondaryReplyBtn().setVisibility(8);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.c7x);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setSwitchSceneAvatar((ImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.c7z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setSwitchSceneName((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.c81);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        setSwitchSceneTip(viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.c82);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        setSwitchSceneTipTv((TextView) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.c80);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        setSwitchClickLayout((ViewGroup) viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.n0r);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        setSmileyBtn((WeImageView) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.t9q);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        setImageBtn((FrameLayout) viewFindViewById7);
        View viewFindViewById8 = findViewById(R.id.t9s);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        setImageBtnRedDot((ImageView) viewFindViewById8);
        View viewFindViewById9 = findViewById(R.id.smx);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        setPostContentContainer((LinearLayout) viewFindViewById9);
        View viewFindViewById10 = findViewById(R.id.smn);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        setPostContentEmoji((ViewGroup) viewFindViewById10);
        View viewFindViewById11 = findViewById(R.id.sms);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        setPostContentImage((ViewGroup) viewFindViewById11);
        View viewFindViewById12 = findViewById(R.id.smw);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        setSelectedImageView((ImageView) viewFindViewById12);
        View viewFindViewById13 = findViewById(R.id.smr);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        setSelectedEmojiView((EmojiStatusView) viewFindViewById13);
        View viewFindViewById14 = findViewById(R.id.sml);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        setCommentContentClose(viewFindViewById14);
        getCommentContentClose().setOnClickListener(new e6(this));
        getSelectedEmojiView().setOnClickListener(new f6(this));
        getSelectedImageView().setOnClickListener(new g6(this));
        View viewFindViewById15 = findViewById(R.id.c6v);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        setEditText((FinderCommentEditText) viewFindViewById15);
        View viewFindViewById16 = findViewById(R.id.lz3);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        setReplyBtn((TextView) viewFindViewById16);
        View viewFindViewById17 = findViewById(R.id.c6x);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        setCommentEditTextLayout(viewFindViewById17);
        View viewFindViewById18 = findViewById(R.id.qhp);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        setCommentDisableLayout(viewFindViewById18);
        View viewFindViewById19 = findViewById(R.id.qhq);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        setCommentEnableLayout(viewFindViewById19);
        this.commentEditTextContainer = (ViewGroup) findViewById(R.id.c6w);
        View viewFindViewById20 = findViewById(R.id.ow9);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        setQuickPickEmoji((FinderEmojiPickView) viewFindViewById20);
        View viewFindViewById21 = findViewById(R.id.g7r);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        setSmileyContainer((FrameLayout) viewFindViewById21);
        View viewFindViewById22 = findViewById(R.id.r_l);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        setLastWordCountTv((TextView) viewFindViewById22);
        View viewFindViewById23 = findViewById(R.id.tbk);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        setLastWordContainer((ViewGroup) viewFindViewById23);
        View viewFindViewById24 = findViewById(R.id.tti);
        kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
        setSecondaryReplyBtn((TextView) viewFindViewById24);
        View viewFindViewById25 = findViewById(R.id.ttj);
        kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
        setSecondarySmileyBtn((ImageView) viewFindViewById25);
        View viewFindViewById26 = findViewById(R.id.ttg);
        kotlin.jvm.internal.o.f(viewFindViewById26, "findViewById(...)");
        setSecondaryImageBtn((FrameLayout) viewFindViewById26);
        View viewFindViewById27 = findViewById(R.id.tth);
        kotlin.jvm.internal.o.f(viewFindViewById27, "findViewById(...)");
        setSecondaryImageBtnRedDot((ImageView) viewFindViewById27);
        ViewGroup.LayoutParams layoutParams = getSecondaryReplyBtn().getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.replyBtnWidth;
        }
        h12.f fVar = h12.f.f257991a;
        fVar.g(getSecondaryReplyBtn(), 14.0f);
        h12.f.i(fVar, getSecondaryReplyBtn(), true, false, 2, null);
        if (com.tencent.mm.ui.oj.C()) {
            getSwitchSceneTip().setBackgroundResource(R.drawable.ad2);
        } else {
            getSwitchSceneTip().setBackgroundResource(R.drawable.ad1);
        }
        fVar.o(getSwitchClickLayout(), true, true);
        fVar.g(getReplyBtn(), 14.0f);
        h12.f.i(fVar, getReplyBtn(), true, false, 2, null);
        h12.f.i(fVar, getSmileyBtn(), true, false, 2, null);
        View viewFindViewById28 = getImageBtn().findViewById(R.id.t9r);
        kotlin.jvm.internal.o.f(viewFindViewById28, "findViewById(...)");
        h12.f.i(fVar, viewFindViewById28, true, false, 2, null);
        getSmileyBtn().setTag(Boolean.FALSE);
        setSmileyPanel(vj.y9.c(getContext(), false));
        getSmileyPanel().setEntranceScene(0);
        getSmileyPanel().setSearchSource(4);
        getSmileyPanel().setBackgroundColor(getContext().getResources().getColor(R.color.mw));
        getSmileyPanel().setTabBackgroundColor(getContext().getResources().getColor(R.color.mw));
        getSmileyPanel().setPanelBackgroundColor(getContext().getResources().getColor(R.color.mw));
        getSmileyPanel().setPanelForeground(null);
        getSmileyPanel().c();
        getSmileyPanel().d(true);
        getSmileyPanel().e(false, false);
        getSmileyPanel().setVisibility(4);
        getSmileyPanel().i();
        p6 p6Var = new p6(this);
        getSmileyPanel().setOnTextOperationListener(p6Var);
        getQuickPickEmoji().setOnTextOperationListener(p6Var);
        FinderEmojiPickView quickPickEmoji = getQuickPickEmoji();
        LinkedList linkedList = quickPickEmoji.f124149h;
        Object obj = quickPickEmoji.f124146e;
        ((gq.y) obj).A(linkedList);
        ((androidx.recyclerview.widget.c2) obj).notifyDataSetChanged();
        float fA = com.tencent.mm.sdk.platformtools.d2.a(getContext());
        boolean canShowEmoji = getQuickPickEmoji().getCanShowEmoji();
        float f16 = this.S;
        if (canShowEmoji) {
            setSmileyPanelHeight(this.smileyPanelHeight + f16);
        } else {
            setSmileyPanelHeight(fA);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) this.smileyPanelHeight);
        getSmileyPanel().setLayoutParams(layoutParams2);
        getSmileyContainer().addView(getSmileyPanel(), layoutParams2);
        getSmileyBtn().setOnClickListener(new h6(this));
        getSecondarySmileyBtn().setOnClickListener(new i6(this));
        getSecondaryImageBtn().setOnClickListener(new j6(this));
        getImageBtn().setOnClickListener(new k6(this));
        setTranslationY(this.smileyPanelHeight);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "translationY: " + getTranslationY() + ", smileyPanelHeight: " + this.smileyPanelHeight + ", quickEmojiHeight: " + f16 + ", canShowEmoji: " + getQuickPickEmoji().getCanShowEmoji() + ", keyBoardHeight: " + fA, null);
        E();
        getReplyBtn().setVisibility(8);
        getReplyBtn().setEnabled(false);
        getReplyBtn().setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_1_5));
        getEditText().addTextChangedListener(new n6(this));
        getEditText().setOnKeyListener(new o6(this));
        b6 b6Var = new b6(new WeakReference(getEditText()));
        b6Var.f1004f = 0;
        b6Var.f1003e = Integer.MAX_VALUE;
        b6Var.f1006h = ph5.c0.d(new c6(this));
        b6Var.d(null);
        C(false);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(getImageBtn(), "send_image_comment");
        aVar.xd(getImageBtn(), 40, 1, false);
        aVar.da(getImageBtn(), new d6(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(android.text.Editable r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 == 0) goto Lc
            int r2 = r4.length()
            if (r2 <= 0) goto Lc
            r2 = r0
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L26
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.CharSequence r4 = wk5.n0.q0(r4)
            java.lang.String r4 = r4.toString()
            int r4 = r4.length()
            if (r4 <= 0) goto L23
            r4 = r0
            goto L24
        L23:
            r4 = r1
        L24:
            if (r4 != 0) goto L33
        L26:
            com.tencent.mm.plugin.finder.view.j7 r4 = r3.postContent
            int r4 = r4.f124425c
            if (r4 == 0) goto L2e
            r4 = r0
            goto L2f
        L2e:
            r4 = r1
        L2f:
            if (r4 == 0) goto L32
            goto L33
        L32:
            r0 = r1
        L33:
            android.widget.TextView r4 = r3.getReplyBtn()
            r4.setEnabled(r0)
            android.widget.TextView r4 = r3.getSecondaryReplyBtn()
            r4.setEnabled(r0)
            if (r0 == 0) goto L53
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources r4 = r4.getResources()
            r0 = 2131102593(0x7f060b81, float:1.7817628E38)
            int r4 = r4.getColor(r0)
            goto L62
        L53:
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources r4 = r4.getResources()
            r0 = 2131099676(0x7f06001c, float:1.7811712E38)
            int r4 = r4.getColor(r0)
        L62:
            android.widget.TextView r0 = r3.getReplyBtn()
            r0.setTextColor(r4)
            android.widget.TextView r0 = r3.getSecondaryReplyBtn()
            r0.setTextColor(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderCommentFooter.p(android.text.Editable):void");
    }

    public final void q(boolean z16) throws Resources.NotFoundException {
        boolean zB = j42.a0.b(this.feedObj, this.fromMention, this.mentionExtFlag);
        boolean z17 = (z16 || this.footerMode == 1) && !zB;
        if (zB) {
            if (z16) {
                getSmileyBtn().setVisibility(8);
                getImageBtn().setVisibility(8);
            } else {
                getSmileyBtn().setVisibility(0);
                getImageBtn().setVisibility(0);
            }
        }
        if (z17 == this.sendBtnVisible) {
            return;
        }
        this.sendBtnVisible = z17;
        if (!z17) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(this.replyBtnWidth, 0);
            valueAnimator.addUpdateListener(new n5(this));
            valueAnimator.setDuration(150L);
            valueAnimator.addListener(new o5(this));
            valueAnimator.start();
            return;
        }
        k(this, this.lastFromName, this.lastActionStrID, this.lastToName, this.lastTag, false, false, false, true, 96, null);
        ValueAnimator valueAnimator2 = new ValueAnimator();
        valueAnimator2.setIntValues(0, this.replyBtnWidth);
        valueAnimator2.addUpdateListener(new l5(this));
        valueAnimator2.setDuration(150L);
        valueAnimator2.addListener(new m5(this));
        valueAnimator2.start();
    }

    public final void r(boolean z16) {
        H(this, 0, null, null, z16, 6, null);
    }

    public final String s(String str) {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a20 a20Var = a20.f118939a;
        int iA = j42.s.a(context, a20Var.R0());
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int iA2 = j42.s.a(context2, a20Var.R0() + 1);
        TextPaint paint = getEditText().getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        return j42.a1.e(paint, str, iA, iA2);
    }

    public final void setBackClickListener(di5.a aVar) {
        this.backClickListener = aVar;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        super.setBackgroundColor(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "setBackgroundColor: " + i16, null);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "setBackgroundResource: " + i16, null);
    }

    public final void setBanSwitchScene(boolean z16) {
        this.banSwitchScene = z16;
    }

    public final void setCommentContentClose(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.commentContentClose = view;
    }

    public final void setCommentDisableLayout(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.commentDisableLayout = view;
    }

    public final void setCommentEditTextContainer(ViewGroup viewGroup) {
        this.commentEditTextContainer = viewGroup;
    }

    public final void setCommentEditTextLayout(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.commentEditTextLayout = view;
    }

    public final void setCommentEnableLayout(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.commentEnableLayout = view;
    }

    public final void setCommentSource(int i16) {
        this.commentSource = i16;
    }

    public final void setCommentTextLimit(int i16) {
        this.commentTextLimit = i16;
    }

    public final void setCommentTextLimitStart(int i16) {
        this.commentTextLimitStart = i16;
    }

    public final void setCommentTextLineLimit(int i16) {
        this.commentTextLineLimit = i16;
    }

    public final void setEditMaxHeight(int i16) {
        this.editMaxHeight = i16;
    }

    public final void setEditText(FinderCommentEditText finderCommentEditText) {
        kotlin.jvm.internal.o.g(finderCommentEditText, "<set-?>");
        this.editText = finderCommentEditText;
    }

    public final void setFeedObj(FinderItem finderItem) {
        this.feedObj = finderItem;
        setScene(j42.i0.F(finderItem != null ? finderItem.getFeedObject() : null));
        C(true);
    }

    public final void setFooterMode(int i16) {
        z4 z4Var = this.modeChangeCallback;
        if (z4Var != null) {
            z4Var.c(this.footerMode, i16);
        }
        this.footerMode = i16;
    }

    public final void setFromMention(boolean z16) {
        this.fromMention = z16;
    }

    public final void setFrozen(boolean z16) {
        this.isFrozen = z16;
    }

    public final void setHideFooterAtModeDefault(boolean z16) {
        setTranslationY(this.smileyPanelHeight + (z16 ? getSmileyPanel().getResources().getDimension(R.dimen.yf) : 0.0f));
        this.isHideFooterAtModeDefault = z16;
    }

    public final void setImageBtn(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.imageBtn = frameLayout;
    }

    public final void setImageBtnRedDot(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.imageBtnRedDot = imageView;
    }

    public final void setLastActionStrID(int i16) {
        this.lastActionStrID = i16;
    }

    public final void setLastFromName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.lastFromName = str;
    }

    public final void setLastTag(Object obj) {
        this.lastTag = obj;
    }

    public final void setLastToName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.lastToName = str;
    }

    public final void setLastWordContainer(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.lastWordContainer = viewGroup;
    }

    public final void setLastWordCountTv(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.lastWordCountTv = textView;
    }

    public final void setMentionBtn(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.mentionBtn = imageView;
    }

    public final void setMentionExtFlag(int i16) {
        this.mentionExtFlag = i16;
    }

    public final void setMentionId(long j16) {
        this.mentionId = j16;
    }

    public final void setModeChangeCallback(z4 z4Var) {
        this.modeChangeCallback = z4Var;
    }

    public final void setPostContent(j7 j7Var) {
        kotlin.jvm.internal.o.g(j7Var, "<set-?>");
        this.postContent = j7Var;
    }

    public final void setPostContentContainer(LinearLayout linearLayout) {
        kotlin.jvm.internal.o.g(linearLayout, "<set-?>");
        this.postContentContainer = linearLayout;
    }

    public final void setPostContentEmoji(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.postContentEmoji = viewGroup;
    }

    public final void setPostContentImage(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.postContentImage = viewGroup;
    }

    public final void setQuickPickEmoji(FinderEmojiPickView finderEmojiPickView) {
        kotlin.jvm.internal.o.g(finderEmojiPickView, "<set-?>");
        this.quickPickEmoji = finderEmojiPickView;
    }

    public final void setReplyBtn(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.replyBtn = textView;
    }

    public final void setReplyBtnWidth(int i16) {
        this.replyBtnWidth = i16;
    }

    public final void setScene(int i16) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        b32.g gVar = b32.h.f11556a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b32.s1 s1VarB = gVar.b(np2.c.e(context));
        if (!(s1VarB != null ? s1VarB.P0() : false)) {
            this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = i16;
        } else {
            this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = 2;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "contact is blocked, scene reset to SCENE_WX", null);
        }
    }

    public final void setSecondaryImageBtn(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.secondaryImageBtn = frameLayout;
    }

    public final void setSecondaryImageBtnRedDot(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.secondaryImageBtnRedDot = imageView;
    }

    public final void setSecondaryReplyBtn(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.secondaryReplyBtn = textView;
    }

    public final void setSecondarySmileyBtn(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.secondarySmileyBtn = imageView;
    }

    public final void setSelectedEmojiView(EmojiStatusView emojiStatusView) {
        kotlin.jvm.internal.o.g(emojiStatusView, "<set-?>");
        this.selectedEmojiView = emojiStatusView;
    }

    public final void setSelectedImageView(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.selectedImageView = imageView;
    }

    public final void setSendBtnVisible(boolean z16) {
        this.sendBtnVisible = z16;
    }

    public final void setShowKeyboard(boolean z16) {
        this.isShowKeyboard = z16;
    }

    public final void setSmileyBtn(WeImageView weImageView) {
        kotlin.jvm.internal.o.g(weImageView, "<set-?>");
        this.smileyBtn = weImageView;
    }

    public final void setSmileyContainer(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.smileyContainer = frameLayout;
    }

    public final void setSmileyPanel(SmileyPanel smileyPanel) {
        kotlin.jvm.internal.o.g(smileyPanel, "<set-?>");
        this.smileyPanel = smileyPanel;
    }

    public final void setSwitchClickLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.switchClickLayout = viewGroup;
    }

    public final void setSwitchSceneAvatar(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.switchSceneAvatar = imageView;
    }

    public final void setSwitchSceneListener(di5.a aVar) {
        this.switchSceneListener = aVar;
    }

    public final void setSwitchSceneName(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.switchSceneName = textView;
    }

    public final void setSwitchSceneTip(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.switchSceneTip = view;
    }

    public final void setSwitchSceneTipTv(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.switchSceneTipTv = textView;
    }

    public final void t(k04 atContact) {
        kotlin.jvm.internal.o.g(atContact, "atContact");
        String string = atContact.getString(2);
        if (string == null || atContact.getString(0) == null) {
            return;
        }
        this.f123180w1.a(atContact);
        String string2 = getEditText().getText().toString();
        int selectionEnd = getEditText().getSelectionEnd();
        int length = string2.length();
        if (selectionEnd > length) {
            selectionEnd = length;
        }
        int i16 = selectionEnd - 1;
        if (i16 < 0) {
            i16 = 0;
        }
        String str = kotlin.jvm.internal.o.b(string2.subSequence(i16, selectionEnd).toString(), "@") ? "" : "@";
        if (selectionEnd > string2.length()) {
            selectionEnd = string2.length();
        }
        StringBuilder sb6 = new StringBuilder();
        String strSubstring = string2.substring(0, selectionEnd);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append(str);
        sb6.append(string);
        sb6.append('\u2005');
        String strSubstring2 = string2.substring(selectionEnd, string2.length());
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        String string3 = sb6.toString();
        int length2 = selectionEnd + str.length() + string.length() + 1;
        FinderCommentEditText editText = getEditText();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        ((w90.e) xVar).getClass();
        editText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string3));
        getEditText().setSelection(length2);
        getEditText().postDelayed(new y5(this), 200L);
        getEditText().postDelayed(new z5(this), 300L);
    }

    public final void u() {
        int i16 = this.footerMode;
        if (i16 == 1) {
            v(true);
        } else if (i16 == 2) {
            G(false);
        }
    }

    public final void v(boolean z16) {
        if (this.isFrozen) {
            return;
        }
        getQuickPickEmoji().setVisibility(0);
        setSmileyIcon(false);
        getSmileyBtn().setTag(Boolean.FALSE);
        if (z16) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(220L).translationY(this.isHideFooterAtModeDefault ? getHeight() : this.smileyPanelHeight).setListener(new q6(this, z16)).start();
        } else {
            getSmileyPanel().animate().alpha(0.0f).setDuration(220L).setListener(new r6(this)).start();
        }
    }

    public final void w(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "onSelectImage", null);
        boolean z16 = false;
        if (!(str == null || str.length() == 0)) {
            com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
            com.tencent.mm.vfs.w6.v(com.tencent.mm.plugin.finder.assist.j9.f96815p);
            String strK = j9Var.k(str);
            im2.l lVar = im2.l.f270995d;
            im2.l lVar2 = im2.l.f270995d;
            String targetPath = j9Var.k(str);
            lVar2.getClass();
            kotlin.jvm.internal.o.g(targetPath, "targetPath");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionManager", "copyToTemp:%s %s", str, targetPath);
            long jD = com.tencent.mm.vfs.w6.d(str, targetPath, false);
            if (com.tencent.mm.vfs.w6.k(targetPath)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionManager", "copy file failed copyRet:" + jD, null);
                z16 = true;
            }
            if (z16) {
                H(this, 2, null, strK, false, 10, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "copy failed", null);
            }
        }
        getEditText().requestFocus();
        postDelayed(new w6(this), 500L);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(boolean r23, boolean r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderCommentFooter.x(boolean, boolean):void");
    }
}
