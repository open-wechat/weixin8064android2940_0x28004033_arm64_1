package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import wq4.a72;
import wq4.an0;
import wq4.ay0;
import wq4.ay1;
import wq4.bj2;
import wq4.cj2;
import wq4.ed2;
import wq4.ex0;
import wq4.f71;
import wq4.fc2;
import wq4.g04;
import wq4.hw1;
import wq4.j82;
import wq4.jp1;
import wq4.k14;
import wq4.kg2;
import wq4.my0;
import wq4.nv0;
import wq4.pw0;
import wq4.q04;
import wq4.q51;
import wq4.r51;
import wq4.rr2;
import wq4.s61;
import wq4.sp0;
import wq4.t72;
import wq4.tb2;
import wq4.tp0;
import wq4.u72;
import wq4.ub2;
import wq4.v04;
import wq4.v72;
import wq4.xe2;
import wq4.yx0;
import wq4.z51;
import wq4.z82;
import wq4.zc2;
import wq4.zd2;

@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u009e\u00032\u00020\u00012\u00020\u0002:\u0002\u009f\u0003B\t\u00a2\u0006\u0006\b\u009c\u0003\u0010\u009d\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\u000bJ\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\rJ\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001dJ\u0006\u0010!\u001a\u00020\rJ\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\"J\u0006\u0010%\u001a\u00020\"J\u0006\u0010&\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0003J\u0006\u0010)\u001a\u00020\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u001a2\u0006\u0010*\u001a\u00020\tJ\u000e\u0010,\u001a\u00020\"2\u0006\u0010*\u001a\u00020\tJ\u000e\u0010-\u001a\u00020\"2\u0006\u0010*\u001a\u00020\tJ\u0006\u0010.\u001a\u00020\u0005J\u0006\u0010/\u001a\u00020\u0005J\u000e\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020\tJ\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\u0006\u00104\u001a\u00020\u0005J\u0006\u00105\u001a\u00020\u0005J\u0006\u00106\u001a\u00020\u0005J\u0006\u00107\u001a\u00020\"J\u0006\u00108\u001a\u00020\"J\u0006\u00109\u001a\u00020\"J\u0006\u0010:\u001a\u00020\"J\u0006\u0010;\u001a\u00020\"J\u0006\u0010<\u001a\u00020\"J\u0006\u0010=\u001a\u00020\"J\u0006\u0010>\u001a\u00020\rJ\u0006\u0010?\u001a\u00020\"J\u0006\u0010@\u001a\u00020\"J\u0006\u0010A\u001a\u00020\"J\u0006\u0010B\u001a\u00020\u0005J\u0006\u0010C\u001a\u00020\u0005J\u000e\u0010E\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\tJ\u000e\u0010F\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\tJ\u0006\u0010G\u001a\u00020\"J\u0006\u0010H\u001a\u00020\"J\u0006\u0010I\u001a\u00020\"J\u0006\u0010J\u001a\u00020\"J\u0006\u0010K\u001a\u00020\"J\u0006\u0010L\u001a\u00020\"J\u0006\u0010M\u001a\u00020\"J\u0006\u0010N\u001a\u00020\"J\u0006\u0010O\u001a\u00020\"J\u000e\u0010Q\u001a\u00020\"2\u0006\u0010P\u001a\u00020\tJ\u0006\u0010R\u001a\u00020\"J\u0006\u0010S\u001a\u00020\"J\u0006\u0010T\u001a\u00020\"J\u0006\u0010U\u001a\u00020\rJ\u0006\u0010V\u001a\u00020\"J\u0006\u0010W\u001a\u00020\"J\u0006\u0010X\u001a\u00020\"J\u000e\u0010Z\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\rJ\u000e\u0010[\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\rJ\u0006\u0010]\u001a\u00020\\J\u0006\u0010^\u001a\u00020\rJ\u0006\u0010_\u001a\u00020\rJ\f\u0010b\u001a\b\u0012\u0004\u0012\u00020a0`J\b\u0010d\u001a\u0004\u0018\u00010cJ\u0006\u0010e\u001a\u00020\"J\u0006\u0010f\u001a\u00020\"J\u0006\u0010g\u001a\u00020\"J\u0006\u0010h\u001a\u00020\"J\u0006\u0010i\u001a\u00020\"J\u0006\u0010j\u001a\u00020\"J\u0006\u0010k\u001a\u00020\"J\u0006\u0010l\u001a\u00020\u0005J\u0006\u0010m\u001a\u00020\u0005J\u0006\u0010n\u001a\u00020\"J\u0006\u0010o\u001a\u00020\"J\u0006\u0010p\u001a\u00020\"J\u0006\u0010q\u001a\u00020\"J\b\u0010s\u001a\u0004\u0018\u00010rJ\u0006\u0010t\u001a\u00020\"J\u000e\u0010v\u001a\u00020\"2\u0006\u0010u\u001a\u00020\tJ\u0006\u0010w\u001a\u00020\"J\u0006\u0010x\u001a\u00020\"J\b\u0010z\u001a\u0004\u0018\u00010yJ\u0006\u0010{\u001a\u00020\tJ\u0006\u0010|\u001a\u00020\"J\u0006\u0010}\u001a\u00020\"J\u0006\u0010~\u001a\u00020\tJ\u0006\u0010\u007f\u001a\u00020\tJ\u0010\u0010\u0081\u0001\u001a\u00020\u00052\u0007\u0010\u0080\u0001\u001a\u00020\"J\u0007\u0010\u0082\u0001\u001a\u00020\"J\u0010\u0010\u0084\u0001\u001a\u00020\u00052\u0007\u0010\u0083\u0001\u001a\u00020\"J\u0007\u0010\u0085\u0001\u001a\u00020\"J\u0007\u0010\u0086\u0001\u001a\u00020\"J\u0007\u0010\u0087\u0001\u001a\u00020\"J\u0007\u0010\u0088\u0001\u001a\u00020\"R2\u0010\u008a\u0001\u001a\u00020\u00032\u0007\u0010\u0089\u0001\u001a\u00020\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R*\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R,\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R)\u0010\u009e\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b\u00a0\u0001\u0010\u00a1\u0001\"\u0006\b\u00a2\u0001\u0010\u00a3\u0001R+\u0010\u00a4\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a4\u0001\u0010\u00a5\u0001\u001a\u0006\b\u00a6\u0001\u0010\u00a7\u0001\"\u0006\b\u00a8\u0001\u0010\u00a9\u0001R)\u0010\u00aa\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00aa\u0001\u0010\u009f\u0001\u001a\u0006\b\u00ab\u0001\u0010\u00a1\u0001\"\u0006\b\u00ac\u0001\u0010\u00a3\u0001R)\u0010\u00ad\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u009f\u0001\u001a\u0006\b\u00ae\u0001\u0010\u00a1\u0001\"\u0006\b\u00af\u0001\u0010\u00a3\u0001R)\u0010\u00b0\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b0\u0001\u0010\u009f\u0001\u001a\u0006\b\u00b1\u0001\u0010\u00a1\u0001\"\u0006\b\u00b2\u0001\u0010\u00a3\u0001R)\u0010\u00b3\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b3\u0001\u0010\u009f\u0001\u001a\u0006\b\u00b4\u0001\u0010\u00a1\u0001\"\u0006\b\u00b5\u0001\u0010\u00a3\u0001R\u001c\u0010\u00b6\u0001\u001a\u00020\u000b8\u0006\u00a2\u0006\u0010\n\u0006\b\u00b6\u0001\u0010\u00b7\u0001\u001a\u0006\b\u00b8\u0001\u0010\u00b9\u0001R)\u0010\u00ba\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ba\u0001\u0010\u009f\u0001\u001a\u0006\b\u00bb\u0001\u0010\u00a1\u0001\"\u0006\b\u00bc\u0001\u0010\u00a3\u0001R)\u0010\u00bd\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00bd\u0001\u0010\u009f\u0001\u001a\u0006\b\u00be\u0001\u0010\u00a1\u0001\"\u0006\b\u00bf\u0001\u0010\u00a3\u0001R)\u0010\u00c0\u0001\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c0\u0001\u0010\u00c1\u0001\u001a\u0006\b\u00c0\u0001\u0010\u00c2\u0001\"\u0006\b\u00c3\u0001\u0010\u00c4\u0001R)\u0010\u00c5\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c5\u0001\u0010\u00b7\u0001\u001a\u0006\b\u00c6\u0001\u0010\u00b9\u0001\"\u0006\b\u00c7\u0001\u0010\u00c8\u0001R)\u0010\u00c9\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c9\u0001\u0010\u009f\u0001\u001a\u0006\b\u00ca\u0001\u0010\u00a1\u0001\"\u0006\b\u00cb\u0001\u0010\u00a3\u0001R)\u0010\u00cc\u0001\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00cc\u0001\u0010\u00c1\u0001\u001a\u0006\b\u00cc\u0001\u0010\u00c2\u0001\"\u0006\b\u00cd\u0001\u0010\u00c4\u0001R+\u0010\u00ce\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ce\u0001\u0010\u00cf\u0001\u001a\u0006\b\u00d0\u0001\u0010\u00d1\u0001\"\u0006\b\u00d2\u0001\u0010\u00d3\u0001R+\u0010\u00d4\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00d4\u0001\u0010\u00cf\u0001\u001a\u0006\b\u00d5\u0001\u0010\u00d1\u0001\"\u0006\b\u00d6\u0001\u0010\u00d3\u0001R+\u0010\u00d7\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00d7\u0001\u0010\u00cf\u0001\u001a\u0006\b\u00d8\u0001\u0010\u00d1\u0001\"\u0006\b\u00d9\u0001\u0010\u00d3\u0001R6\u0010\u00da\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00128\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00da\u0001\u0010\u00cf\u0001\u001a\u0006\b\u00db\u0001\u0010\u00d1\u0001\"\u0006\b\u00dc\u0001\u0010\u00d3\u0001R,\u0010\u00de\u0001\u001a\u0005\u0018\u00010\u00dd\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00de\u0001\u0010\u00df\u0001\u001a\u0006\b\u00e0\u0001\u0010\u00e1\u0001\"\u0006\b\u00e2\u0001\u0010\u00e3\u0001R,\u0010\u00e4\u0001\u001a\u0005\u0018\u00010\u00dd\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e4\u0001\u0010\u00df\u0001\u001a\u0006\b\u00e5\u0001\u0010\u00e1\u0001\"\u0006\b\u00e6\u0001\u0010\u00e3\u0001R$\u0010\u00e9\u0001\u001a\n\u0012\u0005\u0012\u00030\u00e8\u00010\u00e7\u00018\u0006\u00a2\u0006\u0010\n\u0006\b\u00e9\u0001\u0010\u00ea\u0001\u001a\u0006\b\u00eb\u0001\u0010\u00ec\u0001R+\u0010\u00ed\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ed\u0001\u0010\u00ee\u0001\u001a\u0006\b\u00ef\u0001\u0010\u00f0\u0001\"\u0006\b\u00f1\u0001\u0010\u00f2\u0001R\u001d\u0010\u00f3\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000`8\u0002X\u0082\u0004\u00a2\u0006\b\n\u0006\b\u00f3\u0001\u0010\u00f4\u0001R!\u0010\u00f6\u0001\u001a\n\u0012\u0005\u0012\u00030\u00f5\u00010\u00e7\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\b\n\u0006\b\u00f6\u0001\u0010\u00ea\u0001R,\u0010\u00f8\u0001\u001a\u0005\u0018\u00010\u00f7\u00018F@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f8\u0001\u0010\u00f9\u0001\u001a\u0006\b\u00fa\u0001\u0010\u00fb\u0001\"\u0006\b\u00fc\u0001\u0010\u00fd\u0001R+\u0010\u00fe\u0001\u001a\u0004\u0018\u00010\u00078F@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00fe\u0001\u0010\u00ff\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002\"\u0006\b\u0082\u0002\u0010\u0083\u0002R)\u0010\u0084\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0084\u0002\u0010\u009f\u0001\u001a\u0006\b\u0085\u0002\u0010\u00a1\u0001\"\u0006\b\u0086\u0002\u0010\u00a3\u0001R0\u0010\u0088\u0002\u001a\u00030\u0087\u00028\u0006@\u0006X\u0086\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0018\n\u0006\b\u0088\u0002\u0010\u00b7\u0001\u001a\u0006\b\u0089\u0002\u0010\u00b9\u0001\"\u0006\b\u008a\u0002\u0010\u00c8\u0001R+\u0010\u008b\u0002\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008b\u0002\u0010\u00a5\u0001\u001a\u0006\b\u008c\u0002\u0010\u00a7\u0001\"\u0006\b\u008d\u0002\u0010\u00a9\u0001R)\u0010\u008e\u0002\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008e\u0002\u0010\u00b7\u0001\u001a\u0006\b\u008f\u0002\u0010\u00b9\u0001\"\u0006\b\u0090\u0002\u0010\u00c8\u0001R+\u0010\u0091\u0002\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0091\u0002\u0010\u00a5\u0001\u001a\u0006\b\u0092\u0002\u0010\u00a7\u0001\"\u0006\b\u0093\u0002\u0010\u00a9\u0001R)\u0010\u0094\u0002\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0094\u0002\u0010\u00c1\u0001\u001a\u0006\b\u0095\u0002\u0010\u00c2\u0001\"\u0006\b\u0096\u0002\u0010\u00c4\u0001R\u0016\u0010\u0098\u0002\u001a\u0004\u0018\u00010\r8F\u00a2\u0006\b\u001a\u0006\b\u0097\u0002\u0010\u00a7\u0001R*\u0010\u009b\u0002\u001a\u00020\r2\u0007\u0010\u0089\u0001\u001a\u00020\r8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u0099\u0002\u0010\u00a7\u0001\"\u0006\b\u009a\u0002\u0010\u00a9\u0001R0\u0010\u00a1\u0002\u001a\u0005\u0018\u00010\u009c\u00022\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u009c\u00028F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002\"\u0006\b\u009f\u0002\u0010\u00a0\u0002R*\u0010\u00a4\u0002\u001a\u00020\u000b2\u0007\u0010\u0089\u0001\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00a2\u0002\u0010\u00b9\u0001\"\u0006\b\u00a3\u0002\u0010\u00c8\u0001R*\u0010\u00a7\u0002\u001a\u00020\r2\u0007\u0010\u0089\u0001\u001a\u00020\r8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00a5\u0002\u0010\u00a7\u0001\"\u0006\b\u00a6\u0002\u0010\u00a9\u0001R*\u0010\u00aa\u0002\u001a\u00020\r2\u0007\u0010\u0089\u0001\u001a\u00020\r8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00a8\u0002\u0010\u00a7\u0001\"\u0006\b\u00a9\u0002\u0010\u00a9\u0001R)\u0010\u00ac\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\b\u001c\u0010\u00a1\u0001\"\u0006\b\u00ab\u0002\u0010\u00a3\u0001R*\u0010\u00af\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00ad\u0002\u0010\u00a1\u0001\"\u0006\b\u00ae\u0002\u0010\u00a3\u0001R*\u0010\u00b2\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00b0\u0002\u0010\u00a1\u0001\"\u0006\b\u00b1\u0002\u0010\u00a3\u0001R*\u0010\u00b5\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00b3\u0002\u0010\u00a1\u0001\"\u0006\b\u00b4\u0002\u0010\u00a3\u0001R*\u0010\u00b8\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00b6\u0002\u0010\u00a1\u0001\"\u0006\b\u00b7\u0002\u0010\u00a3\u0001R*\u0010\u00bb\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00b9\u0002\u0010\u00a1\u0001\"\u0006\b\u00ba\u0002\u0010\u00a3\u0001R*\u0010\u00be\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00bc\u0002\u0010\u00a1\u0001\"\u0006\b\u00bd\u0002\u0010\u00a3\u0001R*\u0010\u00c1\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00bf\u0002\u0010\u00a1\u0001\"\u0006\b\u00c0\u0002\u0010\u00a3\u0001R*\u0010\u00c4\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00c2\u0002\u0010\u00a1\u0001\"\u0006\b\u00c3\u0002\u0010\u00a3\u0001R*\u0010\u00c7\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00c5\u0002\u0010\u00a1\u0001\"\u0006\b\u00c6\u0002\u0010\u00a3\u0001R*\u0010\u00ca\u0002\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00c8\u0002\u0010\u00a1\u0001\"\u0006\b\u00c9\u0002\u0010\u00a3\u0001R*\u0010\u00cd\u0002\u001a\u00020\r2\u0007\u0010\u0089\u0001\u001a\u00020\r8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00cb\u0002\u0010\u00a7\u0001\"\u0006\b\u00cc\u0002\u0010\u00a9\u0001R\u0014\u0010\u00cf\u0002\u001a\u00020\r8F\u00a2\u0006\b\u001a\u0006\b\u00ce\u0002\u0010\u00a7\u0001R\u001a\u0010\u00d2\u0002\u001a\b\u0012\u0004\u0012\u00020\u001a0`8F\u00a2\u0006\b\u001a\u0006\b\u00d0\u0002\u0010\u00d1\u0002R6\u0010\u00d6\u0002\u001a\b\u0012\u0004\u0012\u00020\u001a0`2\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0`8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00d3\u0002\u0010\u00d1\u0002\"\u0006\b\u00d4\u0002\u0010\u00d5\u0002R6\u0010\u00d9\u0002\u001a\b\u0012\u0004\u0012\u00020\u001a0`2\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0`8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00d7\u0002\u0010\u00d1\u0002\"\u0006\b\u00d8\u0002\u0010\u00d5\u0002R6\u0010\u00dc\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000`2\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000`8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00da\u0002\u0010\u00d1\u0002\"\u0006\b\u00db\u0002\u0010\u00d5\u0002R\u0014\u0010\u00dd\u0002\u001a\u00020\"8F\u00a2\u0006\b\u001a\u0006\b\u00dd\u0002\u0010\u00c2\u0001R\u0014\u0010\u00de\u0002\u001a\u00020\"8F\u00a2\u0006\b\u001a\u0006\b\u00de\u0002\u0010\u00c2\u0001R\u0015\u0010\u00e2\u0002\u001a\u00030\u00df\u00028F\u00a2\u0006\b\u001a\u0006\b\u00e0\u0002\u0010\u00e1\u0002R\u0015\u0010\u00e4\u0002\u001a\u00030\u00df\u00028F\u00a2\u0006\b\u001a\u0006\b\u00e3\u0002\u0010\u00e1\u0002R\u0014\u0010\u00e5\u0002\u001a\u00020\"8F\u00a2\u0006\b\u001a\u0006\b\u00e5\u0002\u0010\u00c2\u0001R\u0014\u0010\u00e6\u0002\u001a\u00020\"8F\u00a2\u0006\b\u001a\u0006\b\u00e6\u0002\u0010\u00c2\u0001R\u0014\u0010\u00e7\u0002\u001a\u00020\"8F\u00a2\u0006\b\u001a\u0006\b\u00e7\u0002\u0010\u00c2\u0001R8\u0010\u00eb\u0002\u001a\t\u0012\u0005\u0012\u00030\u00e8\u00020`2\u000e\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u00e8\u00020`8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00e9\u0002\u0010\u00d1\u0002\"\u0006\b\u00ea\u0002\u0010\u00d5\u0002R8\u0010\u00ee\u0002\u001a\t\u0012\u0005\u0012\u00030\u00e8\u00020`2\u000e\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u00e8\u00020`8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00ec\u0002\u0010\u00d1\u0002\"\u0006\b\u00ed\u0002\u0010\u00d5\u0002R*\u0010\u00f1\u0002\u001a\u00020\u000b2\u0007\u0010\u0089\u0001\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00ef\u0002\u0010\u00b9\u0001\"\u0006\b\u00f0\u0002\u0010\u00c8\u0001R,\u0010\u00f7\u0002\u001a\u00030\u00f2\u00022\b\u0010\u0089\u0001\u001a\u00030\u00f2\u00028F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00f3\u0002\u0010\u00f4\u0002\"\u0006\b\u00f5\u0002\u0010\u00f6\u0002R,\u0010\u00fd\u0002\u001a\u00030\u00f8\u00022\b\u0010\u0089\u0001\u001a\u00030\u00f8\u00028F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00f9\u0002\u0010\u00fa\u0002\"\u0006\b\u00fb\u0002\u0010\u00fc\u0002R,\u0010\u0083\u0003\u001a\u00030\u00fe\u00022\b\u0010\u0089\u0001\u001a\u00030\u00fe\u00028F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u00ff\u0002\u0010\u0080\u0003\"\u0006\b\u0081\u0003\u0010\u0082\u0003R*\u0010\u0086\u0003\u001a\u00020\u000b2\u0007\u0010\u0089\u0001\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u0084\u0003\u0010\u00b9\u0001\"\u0006\b\u0085\u0003\u0010\u00c8\u0001R*\u0010\u0089\u0003\u001a\u00020\u000b2\u0007\u0010\u0089\u0001\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u0087\u0003\u0010\u00b9\u0001\"\u0006\b\u0088\u0003\u0010\u00c8\u0001R*\u0010\u008c\u0003\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u008a\u0003\u0010\u00a1\u0001\"\u0006\b\u008b\u0003\u0010\u00a3\u0001R*\u0010\u008f\u0003\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u008d\u0003\u0010\u00a1\u0001\"\u0006\b\u008e\u0003\u0010\u00a3\u0001R*\u0010\u0092\u0003\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u0090\u0003\u0010\u00a1\u0001\"\u0006\b\u0091\u0003\u0010\u00a3\u0001R\u001c\u0010\u0095\u0003\u001a\n\u0012\u0005\u0012\u00030\u00f5\u00010\u0093\u00038F\u00a2\u0006\b\u001a\u0006\b\u0094\u0003\u0010\u00ec\u0001R0\u0010\u009b\u0003\u001a\u0005\u0018\u00010\u0096\u00032\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0096\u00038F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\b\u0097\u0003\u0010\u0098\u0003\"\u0006\b\u0099\u0003\u0010\u009a\u0003\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u00a0\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "Lgl/d4;", "Ljava/io/Serializable;", "Lcom/tencent/mm/protocal/protobuf/FinderObject;", "obj", "Loh5/f0;", "fixMediaType", "Lwq4/mj;", "getBizInfoByObject", "", "getSubtitleStatus", "", "getId", "", "getUnsignedId", "getExpectId", "Lht4/e0;", "getDBInfo", "Landroid/text/SpannableString;", "createDescriptionFullSpan", "createDescriptionFullSpan2", "createDescSpanWithoutClick", "Landroid/database/Cursor;", "cu", "convertFrom", "mediaId", "Lwq4/q04;", "mediaExt", "getCreateTime", "Lwq4/v04;", "getPostInfo", "field_postinfo", "setPostInfo", "getClientId", "", "isSelfFeed", "isSelfMasterFeed", "isSelfLimitedFeed", "updateNicknameAndDesc", "svrFeed", "updateFinderObject", "getFinderObject", oa.b.INDEX, "getCropInfo", "isNeedCrop", "isNeedVideoCompositionPlay", "setPostWaiting", "setPostFailed", "errCode", "setPostFailedAndNotRetry", "setEventClosed", "setEventExpired", "setPostFailedAndNoAuth", "setPostFinish", "setPostFakeOk", "isEventClosed", "isEventExpired", "isPostFinish", "isPostFailed", "isPostFakeOk", "isPostFailedCanRetry", "isPostNoAuth", "info", "isOldVersion", "isCommentClose", "isChosenComment", "setFinderCommentClose", "cleanFinderCommentClose", "flag", "addFuncFlag", "clearFuncFlag", "isPostFromMP", "isShowSetRingtoneBtn", "isEnableShowSetRingtoneBtn", "isDisableShowSetRingtoneBtn", "isProfileShowFromSns", "isSupportCache", "isPrivate", "isOnlySelfSee", "isNotShare", "shareType", "checkIsEnableShare", "isLiveFeed", "isImageFeed", "isReplayLiveFeed", "getNotShareMsg", "isLive", "isMvFeed", "isVideo", "stage", "trackPost", "trackDraftPost", "Lwq4/s12;", "getFinderLive", "getFromAppId", "getFromAppExtInfo", "Ljava/util/LinkedList;", "Lwq4/sp0;", "getJumpAttachments", "Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;", "getFirstJumpInfo", "isUrlValid", "canHideLike", "replaceMultiTaskWithSeeLater", "showSeeLaterInVideo", "showRedPacketBubble", "showEmotionBubble", "isLiveNoticeHide", "setLiveNoticeHide", "setLiveNoticeShow", "isMemberFeed", "isNativeDramaFeed", "isNativeDramaFeedLock", "isNativeDramaFeedNotFree", "Lwq4/tb2;", "getNativeDramaInfo", "enableNativeDramaEntryPreload", "consumerMode", "isNativeDramaConsumerMode", "isNativeDramaPromotionFeed", "isLiveFeedExptOn", "Lwq4/an0;", "getStyleInfo", "getLocalMemberFeedType", "isNewLifeConnectFeed", "isQAFeed", "getQAType", "getVideoDuration", "posted", "setCommentProductPosted", "disableHelpPromotion", "disable", "setDisableHelpPromotion", "canShowSubtitle", "canShowSubtitleBtn", "isMsgLikeEvent", "isDisableFeedCarousel", "value", "feedObject", "Lcom/tencent/mm/protocal/protobuf/FinderObject;", "getFeedObject", "()Lcom/tencent/mm/protocal/protobuf/FinderObject;", "setFeedObject", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "Lcom/tencent/mm/plugin/finder/assist/r0;", "topicClickExtra", "Lcom/tencent/mm/plugin/finder/assist/r0;", "getTopicClickExtra", "()Lcom/tencent/mm/plugin/finder/assist/r0;", "setTopicClickExtra", "(Lcom/tencent/mm/plugin/finder/assist/r0;)V", "Lwq4/pw0;", "enhanceTriggerConfig", "Lwq4/pw0;", "getEnhanceTriggerConfig", "()Lwq4/pw0;", "setEnhanceTriggerConfig", "(Lwq4/pw0;)V", "commentScene", "I", "getCommentScene", "()I", "setCommentScene", "(I)V", "ecSource", "Ljava/lang/String;", "getEcSource", "()Ljava/lang/String;", "setEcSource", "(Ljava/lang/String;)V", "shareScene", "getShareScene", "setShareScene", "profileTabScene", "getProfileTabScene", "setProfileTabScene", "profileTabIndex", "getProfileTabIndex", "setProfileTabIndex", "profileTabSize", "getProfileTabSize", "setProfileTabSize", "timestamps", "J", "getTimestamps", "()J", "fromType", "getFromType", "setFromType", "mediaType", "getMediaType", "setMediaType", "isRelatedItem", "Z", "()Z", "setRelatedItem", "(Z)V", "relatedFeedId", "getRelatedFeedId", "setRelatedFeedId", "(J)V", "columnId", "getColumnId", "setColumnId", "isPreview", "setPreview", "nickNameSpan", "Landroid/text/SpannableString;", "getNickNameSpan", "()Landroid/text/SpannableString;", "setNickNameSpan", "(Landroid/text/SpannableString;)V", "flowCardDescSpan", "getFlowCardDescSpan", "setFlowCardDescSpan", "descriptionSpan", "getDescriptionSpan", "setDescriptionSpan", "descriptionFullSpan", "getDescriptionFullSpan", "setDescriptionFullSpan", "Lrb5/a;", "descLayout", "Lrb5/a;", "getDescLayout", "()Lrb5/a;", "setDescLayout", "(Lrb5/a;)V", "cardDescLayout", "getCardDescLayout", "setCardDescLayout", "", "Lcom/tencent/mm/plugin/finder/assist/r9;", "topicList", "Ljava/util/List;", "getTopicList", "()Ljava/util/List;", "liveFinderMedia", "Lwq4/q04;", "getLiveFinderMedia", "()Lwq4/q04;", "setLiveFinderMedia", "(Lwq4/q04;)V", "_clipListExt", "Ljava/util/LinkedList;", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "foldedFeeds", "Lwq4/ay0;", "foldedLayout", "Lwq4/ay0;", "getFoldedLayout", "()Lwq4/ay0;", "setFoldedLayout", "(Lwq4/ay0;)V", "bizInfo", "Lwq4/mj;", "getBizInfo", "()Lwq4/mj;", "setBizInfo", "(Lwq4/mj;)V", "feedSource", "getFeedSource", "setFeedSource", "Loh5/x;", "unreadExpiredTime", "getUnreadExpiredTime-s-VKNKU", "setUnreadExpiredTime-VKZWuLQ", "encryptedObjectId", "getEncryptedObjectId", "setEncryptedObjectId", "msgId", "getMsgId", "setMsgId", "msgTalker", "getMsgTalker", "setMsgTalker", "showExtendLink", "getShowExtendLink", "setShowExtendLink", "getAvatarUrl", "avatarUrl", "getObjectNonceId", "setObjectNonceId", "objectNonceId", "Lwq4/jp1;", "getLiveInfo", "()Lwq4/jp1;", "setLiveInfo", "(Lwq4/jp1;)V", "liveInfo", "getLocalId", "setLocalId", gl.d4.COL_LOCALID, "getNickName", "setNickName", "nickName", "getUserName", "setUserName", "userName", "setCreateTime", "createTime", "getLikeFlag", "setLikeFlag", "likeFlag", "getFavFlag", "setFavFlag", "favFlag", "getForwardCount", "setForwardCount", "forwardCount", "getReadCount", "setReadCount", "readCount", "getFollowCount", "setFollowCount", "followCount", "getLikeCount", "setLikeCount", "likeCount", "getFavCount", "setFavCount", "favCount", "getMentionListSelected", "setMentionListSelected", "mentionListSelected", "getFriendLikeCount", "setFriendLikeCount", "friendLikeCount", "getCommentCount", "setCommentCount", "commentCount", "getDescription", "setDescription", "description", "getDebugDescription", "debugDescription", "getLiveMediaList", "()Ljava/util/LinkedList;", "liveMediaList", "getMediaList", "setMediaList", "(Ljava/util/LinkedList;)V", "mediaList", "getMediaExtList", "setMediaExtList", gl.d4.COL_MEDIAEXTLIST, "getClipListExt", "setClipListExt", "clipListExt", "isNewLife", "isNewLifeConnect", "", "getNewLifePictureRatio", "()D", "newLifePictureRatio", "getNewLifeFinderPictureRatio", "newLifeFinderPictureRatio", "isLongVideo", "isProductAttached", "isReplayVideo", "Lcom/tencent/mm/protocal/protobuf/FinderCommentInfo;", "getLikeList", "setLikeList", "likeList", "getCommentList", "setCommentList", "commentList", "getLastPlayTime", "setLastPlayTime", "lastPlayTime", "Lwq4/a72;", com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, "()Lwq4/a72;", "setLocation", "(Lwq4/a72;)V", oa.b.LOCATION, "Lwq4/ex0;", "getExtReading", "()Lwq4/ex0;", "setExtReading", "(Lwq4/ex0;)V", "extReading", "Lcom/tencent/mm/protocal/protobuf/FinderContact;", "getRefObjectContact", "()Lcom/tencent/mm/protocal/protobuf/FinderContact;", "setRefObjectContact", "(Lcom/tencent/mm/protocal/protobuf/FinderContact;)V", "refObjectContact", "getRefObjectFlag", "setRefObjectFlag", "refObjectFlag", "getRefObjectId", "setRefObjectId", "refObjectId", "getComment_close", "setComment_close", "comment_close", "getPrivate_flag", "setPrivate_flag", "private_flag", "getStickyTime", "setStickyTime", "stickyTime", "", "getFoldedFeedList", "foldedFeedList", "Lwq4/nv0;", "getCustomData", "()Lwq4/nv0;", "setCustomData", "(Lwq4/nv0;)V", gl.d4.COL_CUSTOMDATA, "<init>", "()V", "Companion", "com/tencent/mm/plugin/finder/storage/o30", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderItem extends gl.d4 implements Serializable {
    public static final o30 Companion = new o30(null);
    private static final String TAG;
    private static final int _2A;
    private static boolean debugOnlySelfSee;
    private static final ht4.e0 info;
    private static final int layoutWidth;
    private static MMNeat7extView preMeasuredTextView;
    private final LinkedList<FinderItem> _clipListExt;
    private wq4.mj bizInfo;
    private rb5.a cardDescLayout;
    private int columnId;
    private int commentScene;
    private rb5.a descLayout;
    private SpannableString descriptionFullSpan;
    private SpannableString descriptionSpan;
    private String ecSource;
    private String encryptedObjectId;
    private pw0 enhanceTriggerConfig;
    private FinderObject feedObject;
    private int feedSource;
    private SpannableString flowCardDescSpan;
    private List<BaseFinderFeed> foldedFeeds;
    private ay0 foldedLayout;
    private int fromType;
    private boolean isPreview;
    private boolean isRelatedItem;
    private q04 liveFinderMedia;
    private int mediaType;
    private long msgId;
    private String msgTalker;
    private SpannableString nickNameSpan;
    private int profileTabIndex;
    private int profileTabScene;
    private int profileTabSize;
    private long relatedFeedId;
    private int shareScene;
    private boolean showExtendLink;
    private final long timestamps;
    private com.tencent.mm.plugin.finder.assist.r0 topicClickExtra;
    private final List<com.tencent.mm.plugin.finder.assist.r9> topicList;
    private long unreadExpiredTime;

    static {
        ht4.e0 e0VarInitAutoDBInfo = gl.d4.initAutoDBInfo(FinderItem.class);
        kotlin.jvm.internal.o.f(e0VarInitAutoDBInfo, "initAutoDBInfo(...)");
        info = e0VarInitAutoDBInfo;
        TAG = "Finder.FinderItem";
        int dimension = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cn);
        _2A = dimension;
        layoutWidth = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDisplayMetrics().widthPixels - ((int) (dimension * 2.5f));
    }

    public FinderItem() {
        FinderObject finderObject = new FinderObject();
        finderObject.setObjectDesc(new FinderObjectDesc());
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc != null) {
            objectDesc.setLocation(new a72());
        }
        this.feedObject = finderObject;
        this.topicClickExtra = new com.tencent.mm.plugin.finder.assist.r0(0L, 0, null, null, 14, null);
        this.timestamps = nt0.kc.c();
        this.topicList = new ArrayList();
        this._clipListExt = new LinkedList<>();
        this.foldedFeeds = new ArrayList();
        this.msgTalker = "";
    }

    private final void fixMediaType(FinderObject finderObject) {
        LinkedList<FinderMedia> media;
        int i16 = j42.i0.i(finderObject);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (media = objectDesc.getMedia()) == null) {
            return;
        }
        for (FinderMedia finderMedia : media) {
            if (finderMedia.getMediaType() == 0) {
                finderMedia.setMediaType(i16);
            }
        }
    }

    private final wq4.mj getBizInfoByObject(FinderObject obj) {
        FinderContact contact = obj.getContact();
        if (contact != null) {
            return b32.d.b(contact, false);
        }
        return null;
    }

    private static final int getFinderLive$getChargeFlag(String str, jp1 jp1Var) {
        ay1 ay1Var;
        if (((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(str, jp1Var)) {
            return ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zd(jp1Var) ? 6 : 4;
        }
        if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(jp1Var)) {
            return 2;
        }
        if (jp1Var == null || (ay1Var = (ay1) jp1Var.getCustom(28)) == null) {
            return 0;
        }
        return ay1Var.getInteger(0);
    }

    private final int getSubtitleStatus() {
        zd2 object_extend = this.feedObject.getObject_extend();
        if (object_extend == null) {
            return 0;
        }
        long j16 = object_extend.getLong(30);
        if ((j16 & 256) != 256) {
            return 0;
        }
        return (j16 & 16384) == 16384 ? 2 : 1;
    }

    public final void addFuncFlag(int i16) {
        FinderObject finderObject = this.feedObject;
        int func_flag = finderObject.getFunc_flag();
        Pattern pattern = ah0.v.f3296a;
        finderObject.setFunc_flag(i16 | func_flag);
    }

    public final boolean canHideLike() {
        return (this.feedObject.getFunc_flag() & 256) > 0;
    }

    public final boolean canShowSubtitle() {
        return getSubtitleStatus() == 1;
    }

    public final boolean canShowSubtitleBtn() {
        return (j42.i0.C(this.feedObject) && getSubtitleStatus() == 2) || getSubtitleStatus() == 1;
    }

    public final boolean checkIsEnableShare(int shareType) {
        if (shareType != 102) {
            if (shareType == 103 && ((this.feedObject.getObjectStatus() & 1) != 0 || (this.feedObject.getObjectStatus() & 2) != 0 || (this.feedObject.getPermissionFlag() & 1) != 0)) {
                return false;
            }
        } else if ((this.feedObject.getObjectStatus() & 1) != 0 || (this.feedObject.getObjectStatus() & 2) != 0 || (this.feedObject.getPermissionFlag() & 128) != 0) {
            return false;
        }
        return true;
    }

    public final void cleanFinderCommentClose() {
        FinderObject finderObject = this.feedObject;
        int commentClose = finderObject.getCommentClose();
        Pattern pattern = ah0.v.f3296a;
        finderObject.setCommentClose(commentClose & (-2));
    }

    public final void clearFuncFlag(int i16) {
        FinderObject finderObject = this.feedObject;
        int func_flag = finderObject.getFunc_flag();
        Pattern pattern = ah0.v.f3296a;
        finderObject.setFunc_flag((~i16) & func_flag);
    }

    @Override // gl.d4, ht4.f0
    public void convertFrom(Cursor cu5) {
        kotlin.jvm.internal.o.g(cu5, "cu");
        super.convertFrom(cu5);
        FinderObject finderObject = this.field_finderObject;
        if (finderObject == null) {
            finderObject = new FinderObject();
        }
        setFeedObject(finderObject);
        String username = this.feedObject.getUsername();
        if (username == null || username.length() == 0) {
            this.feedObject.setUsername(k12.b.f285577e.A());
        }
        this.mediaType = j42.i0.i(this.feedObject);
    }

    public final SpannableString createDescSpanWithoutClick() {
        rr2 topic;
        FinderObject finderObject = this.feedObject;
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        String string = (objectDesc == null || (topic = objectDesc.getTopic()) == null) ? null : topic.getString(0);
        SpannableString spannableString = this.descriptionSpan;
        if (spannableString == null) {
            spannableString = new SpannableString("");
        }
        SpannableString spannableString2 = spannableString;
        long j16 = this.field_id;
        List<com.tencent.mm.plugin.finder.assist.r9> list = this.topicList;
        LinkedList<FinderContact> mentionedUserContact = finderObject.getMentionedUserContact();
        if (mentionedUserContact == null) {
            mentionedUserContact = new LinkedList<>();
        }
        LinkedList<FinderContact> linkedList = mentionedUserContact;
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        LinkedList<z82> mentionedUser = objectDesc2 != null ? objectDesc2.getMentionedUser() : null;
        return ((dz0.d2) paVar).gc(string, spannableString2, j16, list, linkedList, mentionedUser == null ? new LinkedList<>() : mentionedUser, p30.f120209d, q30.f120260d);
    }

    public final SpannableString createDescriptionFullSpan() {
        SpannableString spannableStringCreateDescriptionFullSpan2 = createDescriptionFullSpan2();
        setDescriptionFullSpan(spannableStringCreateDescriptionFullSpan2);
        return spannableStringCreateDescriptionFullSpan2;
    }

    public final SpannableString createDescriptionFullSpan2() {
        rr2 topic;
        FinderObject finderObject = this.feedObject;
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        String string = (objectDesc == null || (topic = objectDesc.getTopic()) == null) ? null : topic.getString(0);
        SpannableString spannableString = this.descriptionSpan;
        if (spannableString == null) {
            spannableString = new SpannableString("");
        }
        SpannableString spannableString2 = spannableString;
        long j16 = this.field_id;
        List<com.tencent.mm.plugin.finder.assist.r9> list = this.topicList;
        LinkedList<FinderContact> mentionedUserContact = finderObject.getMentionedUserContact();
        if (mentionedUserContact == null) {
            mentionedUserContact = new LinkedList<>();
        }
        LinkedList<FinderContact> linkedList = mentionedUserContact;
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        LinkedList<z82> mentionedUser = objectDesc2 != null ? objectDesc2.getMentionedUser() : null;
        return ((dz0.d2) paVar).gc(string, spannableString2, j16, list, linkedList, mentionedUser == null ? new LinkedList<>() : mentionedUser, new r30(this), new s30(this));
    }

    public final boolean disableHelpPromotion() {
        zd2 object_extend = this.feedObject.getObject_extend();
        return ((object_extend != null ? object_extend.getLong(30) : 0L) & 32) == 32;
    }

    public final boolean enableNativeDramaEntryPreload() {
        xe2 xe2Var;
        zd2 object_extend = this.feedObject.getObject_extend();
        if (object_extend != null && (xe2Var = (xe2) object_extend.getCustom(51)) != null) {
            tb2 tb2Var = (tb2) xe2Var.getCustom(0);
            if ((tb2Var != null ? tb2Var.getInteger(8) : 0) == 0) {
                ub2 ub2Var = (ub2) xe2Var.getCustom(4);
                if ((ub2Var != null ? ub2Var.getInteger(0) : 0) == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String getAvatarUrl() {
        String string;
        FinderContact contact = this.feedObject.getContact();
        String headUrl = contact != null ? contact.getHeadUrl() : null;
        if (!j42.i0.B(this.feedObject)) {
            return headUrl;
        }
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        FinderObject finderObject = this.feedObject;
        ((dz0.w6) f5Var).getClass();
        wq4.f1 f1VarB = j42.b0.b(finderObject);
        return (f1VarB == null || (string = f1VarB.getString(1)) == null) ? headUrl : string;
    }

    public final wq4.mj getBizInfo() {
        FinderContact contact = this.feedObject.getContact();
        if (contact != null) {
            return b32.d.b(contact, false);
        }
        return null;
    }

    public final rb5.a getCardDescLayout() {
        return this.cardDescLayout;
    }

    public final String getClientId() {
        String string = getPostInfo().getString(0);
        return string == null ? "" : string;
    }

    public final LinkedList<FinderItem> getClipListExt() {
        g04 g04Var;
        LinkedList<s61> list;
        if (this._clipListExt.isEmpty() && (g04Var = this.field_clipList) != null && (list = g04Var.getList(0)) != null) {
            for (s61 s61Var : list) {
                LinkedList<FinderItem> linkedList = this._clipListExt;
                o30 o30Var = Companion;
                kotlin.jvm.internal.o.d(s61Var);
                linkedList.add(o30Var.g(s61Var, 0L));
            }
        }
        return this._clipListExt;
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final int getCommentCount() {
        return this.feedObject.getCommentCount();
    }

    public final LinkedList<FinderCommentInfo> getCommentList() {
        LinkedList<FinderCommentInfo> commentList = this.feedObject.getCommentList();
        kotlin.jvm.internal.o.f(commentList, "getCommentList(...)");
        return commentList;
    }

    public final int getCommentScene() {
        return this.commentScene;
    }

    public final int getComment_close() {
        return this.feedObject.getCommentClose();
    }

    public final int getCreateTime() {
        return this.feedObject.getCreatetime();
    }

    public final q04 getCropInfo(int i16) {
        LinkedList<q04> mediaList = getMediaList();
        if (mediaList != null) {
            return (q04) ph5.n0.Y(mediaList, i16);
        }
        return null;
    }

    public final nv0 getCustomData() {
        return this.field_customData;
    }

    @Override // gl.d4, ht4.f0
    public ht4.e0 getDBInfo() {
        return info;
    }

    public final String getDebugDescription() {
        String description = getDescription();
        String strSubstring = description.substring(0, Math.min(description.length(), 3));
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final rb5.a getDescLayout() {
        return this.descLayout;
    }

    public final String getDescription() {
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        String description = objectDesc != null ? objectDesc.getDescription() : null;
        return description == null ? "" : description;
    }

    public final SpannableString getDescriptionFullSpan() {
        return this.descriptionFullSpan;
    }

    public final SpannableString getDescriptionSpan() {
        return this.descriptionSpan;
    }

    public final String getEcSource() {
        return this.ecSource;
    }

    public final String getEncryptedObjectId() {
        return this.encryptedObjectId;
    }

    public final pw0 getEnhanceTriggerConfig() {
        return this.enhanceTriggerConfig;
    }

    public final long getExpectId() {
        long j16 = this.field_id;
        return j16 == 0 ? getLocalId() : j16;
    }

    public final ex0 getExtReading() {
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        ex0 extReading = objectDesc != null ? objectDesc.getExtReading() : null;
        if (extReading != null) {
            return extReading;
        }
        ex0 ex0Var = new ex0();
        ex0Var.set(0, "");
        ex0Var.set(1, "");
        return ex0Var;
    }

    public final int getFavCount() {
        return this.feedObject.getFavCount();
    }

    public final int getFavFlag() {
        return this.feedObject.getFavFlag();
    }

    public final FinderObject getFeedObject() {
        return this.feedObject;
    }

    public final int getFeedSource() {
        return this.feedSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.s12 getFinderLive() {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.storage.FinderItem.getFinderLive():wq4.s12");
    }

    public final FinderObject getFinderObject() {
        return this.feedObject;
    }

    public final FinderJumpInfo getFirstJumpInfo() {
        f71 f71Var;
        sp0 sp0Var = (sp0) ph5.n0.X(getJumpAttachments());
        if (sp0Var == null || (f71Var = (f71) sp0Var.getCustom(3)) == null) {
            return null;
        }
        return (FinderJumpInfo) f71Var.getCustom(0);
    }

    public final SpannableString getFlowCardDescSpan() {
        return this.flowCardDescSpan;
    }

    public final List<BaseFinderFeed> getFoldedFeedList() {
        ArrayList<FinderObject> arrayList;
        LinkedList list;
        if (com.tencent.mm.sdk.platformtools.x8.L0(this.foldedFeeds)) {
            ay0 foldedLayout = getFoldedLayout();
            ArrayList arrayList2 = null;
            if (!com.tencent.mm.sdk.platformtools.x8.L0(foldedLayout != null ? foldedLayout.getList(1) : null)) {
                ay0 foldedLayout2 = getFoldedLayout();
                if (foldedLayout2 == null || (list = foldedLayout2.getList(1)) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        FinderObject finderObject = (FinderObject) obj;
                        if ((finderObject != null ? finderObject.getObjectDesc() : null) != null) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList != null) {
                    arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                    for (FinderObject finderObject2 : arrayList) {
                        o30 o30Var = Companion;
                        kotlin.jvm.internal.o.d(finderObject2);
                        FinderItem finderItemA = o30Var.a(finderObject2, 1);
                        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                        arrayList2.add(dl2.t.f214868a.p(finderItemA));
                    }
                }
                List<BaseFinderFeed> list2 = this.foldedFeeds;
                List list3 = arrayList2;
                if (arrayList2 == null) {
                    list3 = ph5.p0.f327427d;
                }
                list2.addAll(list3);
            }
        }
        return this.foldedFeeds;
    }

    public final ay0 getFoldedLayout() {
        return this.feedObject.getFoldedLayout();
    }

    public final int getFollowCount() {
        return this.feedObject.getFollowCount();
    }

    public final int getForwardCount() {
        return this.feedObject.getForwardCount();
    }

    public final int getFriendLikeCount() {
        return this.feedObject.getFriendLikeCount();
    }

    public final String getFromAppExtInfo() {
        my0 fromApp;
        String string;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        return (objectDesc == null || (fromApp = objectDesc.getFromApp()) == null || (string = fromApp.getString(5)) == null) ? "" : string;
    }

    public final String getFromAppId() {
        my0 fromApp;
        String string;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        return (objectDesc == null || (fromApp = objectDesc.getFromApp()) == null || (string = fromApp.getString(0)) == null) ? "" : string;
    }

    public final int getFromType() {
        return this.fromType;
    }

    public final long getId() {
        return this.field_id;
    }

    public final LinkedList<sp0> getJumpAttachments() {
        Collection<? extends sp0> linkedList;
        LinkedList list;
        LinkedList<sp0> linkedList2 = new LinkedList<>();
        tp0 attachmentList = this.feedObject.getAttachmentList();
        if (attachmentList == null || (list = attachmentList.getList(0)) == null) {
            linkedList = new LinkedList<>();
        } else {
            linkedList = new ArrayList<>();
            for (Object obj : list) {
                if (((sp0) obj).getInteger(0) == 3) {
                    linkedList.add(obj);
                }
            }
        }
        linkedList2.addAll(linkedList);
        return linkedList2;
    }

    public final long getLastPlayTime() {
        kg2 playhistory_info = this.feedObject.getPlayhistory_info();
        if (playhistory_info != null) {
            return playhistory_info.getLong(1);
        }
        return 0L;
    }

    public final int getLikeCount() {
        return this.feedObject.getLikeCount();
    }

    public final int getLikeFlag() {
        return this.feedObject.getLikeFlag();
    }

    public final LinkedList<FinderCommentInfo> getLikeList() {
        LinkedList<FinderCommentInfo> likeList = this.feedObject.getLikeList();
        kotlin.jvm.internal.o.f(likeList, "getLikeList(...)");
        return likeList;
    }

    public final q04 getLiveFinderMedia() {
        return this.liveFinderMedia;
    }

    public final jp1 getLiveInfo() {
        return this.feedObject.getLiveInfo();
    }

    public final LinkedList<q04> getLiveMediaList() {
        LinkedList<FinderMedia> media;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        return (objectDesc == null || (media = objectDesc.getMedia()) == null) ? new LinkedList<>() : cl2.z.h(media);
    }

    public final long getLocalId() {
        return this.field_localId;
    }

    public final int getLocalMemberFeedType() {
        return isQAFeed() ? 2 : 1;
    }

    public final a72 getLocation() {
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        a72 location = objectDesc != null ? objectDesc.getLocation() : null;
        if (location != null) {
            return location;
        }
        a72 a72Var = new a72();
        a72Var.set(2, "");
        a72Var.set(3, "");
        return a72Var;
    }

    public final LinkedList<q04> getMediaExtList() {
        k14 k14Var = this.field_mediaExtList;
        LinkedList<q04> list = k14Var != null ? k14Var.getList(0) : null;
        return list == null ? new LinkedList<>() : list;
    }

    public final LinkedList<q04> getMediaList() {
        ArrayList arrayList;
        LinkedList<v72> list;
        LinkedList<FinderMedia> media;
        String string;
        jp1 liveInfo;
        int i16 = 3;
        int i17 = 1;
        int i18 = 0;
        if (this.mediaType == 9) {
            if (this.liveFinderMedia == null) {
                q04 q04Var = new q04();
                FinderObject finderObject = this.feedObject;
                if (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null || (string = liveInfo.getString(3)) == null) {
                    string = "";
                }
                q04Var.set(0, string);
                q04Var.set(2, 9);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(((q04) ph5.n0.V(getLiveMediaList())).getString(1));
                String string2 = ((q04) ph5.n0.V(getLiveMediaList())).getString(19);
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (string2 == null) {
                    string2 = "";
                }
                sb6.append(string2);
                q04Var.set(1, sb6.toString());
                q04Var.set(3, 0);
                q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.a(q04Var.getString(0)));
                q04Var.set(46, j42.k.k(q04Var.getString(1)));
                q04Var.set(4, Float.valueOf(1000.0f));
                q04Var.set(5, Float.valueOf(1167.0f));
                q04Var.set(6, "");
                q04Var.set(7, 0);
                q04Var.set(8, 0);
                this.liveFinderMedia = q04Var;
            }
            LinkedList<q04> linkedList = new LinkedList<>();
            q04 q04Var2 = this.liveFinderMedia;
            if (q04Var2 != null) {
                linkedList.add(q04Var2);
            }
            return linkedList;
        }
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        LinkedList<q04> linkedList2 = (objectDesc == null || (media = objectDesc.getMedia()) == null) ? new LinkedList<>() : cl2.z.h(media);
        String str = TAG;
        StringBuilder sb7 = new StringBuilder("getMediaList mediaExtList:");
        sb7.append(getMediaExtList().size());
        sb7.append(" specList:");
        q04 q04Var3 = (q04) ph5.n0.X(linkedList2);
        if (q04Var3 == null || (list = q04Var3.getList(15)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (v72 v72Var : list) {
                kotlin.jvm.internal.o.d(v72Var);
                arrayList.add("Spec[" + v72Var.getString(i18) + ' ' + v72Var.getString(i16) + ' ' + com.tencent.mm.sdk.platformtools.x8.e0(v72Var.getInteger(i17)) + ' ' + v72Var.getInteger(2) + ' ' + v72Var.getInteger(6) + ' ' + v72Var.getInteger(7) + ']');
                i16 = 3;
                i17 = 1;
                i18 = 0;
            }
        }
        sb7.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        return getMediaExtList().size() > 0 ? getMediaExtList() : linkedList2;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final int getMentionListSelected() {
        return this.feedObject.getMentionedListSelected();
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final String getMsgTalker() {
        return this.msgTalker;
    }

    public final tb2 getNativeDramaInfo() {
        xe2 xe2Var;
        zd2 object_extend = this.feedObject.getObject_extend();
        if (object_extend == null || (xe2Var = (xe2) object_extend.getCustom(51)) == null) {
            return null;
        }
        return (tb2) xe2Var.getCustom(0);
    }

    public final double getNewLifeFinderPictureRatio() {
        fc2 finder_newlife_desc;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if (objectDesc == null || (finder_newlife_desc = objectDesc.getFinder_newlife_desc()) == null) {
            return 0.0d;
        }
        return finder_newlife_desc.getDouble(6);
    }

    public final double getNewLifePictureRatio() {
        fc2 finder_newlife_desc;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if (objectDesc == null || (finder_newlife_desc = objectDesc.getFinder_newlife_desc()) == null) {
            return 0.0d;
        }
        return finder_newlife_desc.getDouble(2);
    }

    public final String getNickName() {
        String nickname = this.feedObject.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        if (!j42.i0.B(this.feedObject)) {
            return nickname;
        }
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        FinderObject finderObject = this.feedObject;
        ((dz0.w6) f5Var).getClass();
        wq4.f1 f1VarB = j42.b0.b(finderObject);
        String string = f1VarB != null ? f1VarB.getString(0) : null;
        return string == null ? nickname : string;
    }

    public final SpannableString getNickNameSpan() {
        return this.nickNameSpan;
    }

    public final String getNotShareMsg() {
        String sendShareFavWording = this.feedObject.getSendShareFavWording();
        return sendShareFavWording == null ? "" : sendShareFavWording;
    }

    public final String getObjectNonceId() {
        String objectNonceId = this.feedObject.getObjectNonceId();
        return objectNonceId == null ? "" : objectNonceId;
    }

    public final v04 getPostInfo() {
        v04 v04Var = this.field_postinfo;
        return v04Var == null ? new v04() : v04Var;
    }

    public final int getPrivate_flag() {
        return this.feedObject.getPrivateFlag();
    }

    public final int getProfileTabIndex() {
        return this.profileTabIndex;
    }

    public final int getProfileTabScene() {
        return this.profileTabScene;
    }

    public final int getProfileTabSize() {
        return this.profileTabSize;
    }

    public final int getQAType() {
        j82 member_qa_vo;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if (objectDesc == null || (member_qa_vo = objectDesc.getMember_qa_vo()) == null) {
            return 0;
        }
        return member_qa_vo.getInteger(0);
    }

    public final int getReadCount() {
        return this.feedObject.getReadCount();
    }

    public final FinderContact getRefObjectContact() {
        FinderContact refObjectContact = this.feedObject.getRefObjectContact();
        return refObjectContact == null ? new FinderContact() : refObjectContact;
    }

    public final long getRefObjectFlag() {
        return this.feedObject.getRefObjectFlag();
    }

    public final long getRefObjectId() {
        return this.feedObject.getRefObjectId();
    }

    public final long getRelatedFeedId() {
        return this.relatedFeedId;
    }

    public final int getShareScene() {
        return this.shareScene;
    }

    public final boolean getShowExtendLink() {
        return this.showExtendLink;
    }

    public final int getStickyTime() {
        return this.feedObject.getStickyTime();
    }

    public final an0 getStyleInfo() {
        return Companion.d(this.feedObject);
    }

    public final long getTimestamps() {
        return this.timestamps;
    }

    public final com.tencent.mm.plugin.finder.assist.r0 getTopicClickExtra() {
        return this.topicClickExtra;
    }

    public final List<com.tencent.mm.plugin.finder.assist.r9> getTopicList() {
        return this.topicList;
    }

    /* renamed from: getUnreadExpiredTime-s-VKNKU, reason: from getter */
    public final long getUnreadExpiredTime() {
        return this.unreadExpiredTime;
    }

    public final String getUnsignedId() {
        return ah0.v.t(getId());
    }

    public final String getUserName() {
        String username = this.feedObject.getUsername();
        return username == null ? "" : username;
    }

    public final int getVideoDuration() {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2 = this.feedObject.getObjectDesc();
        if (!(objectDesc2 != null && objectDesc2.getMediaType() == 4) || (objectDesc = this.feedObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) {
            return 0;
        }
        return finderMedia.getVideoDuration();
    }

    public final String info() {
        String strSubstring;
        StringBuilder sb6 = new StringBuilder("id:");
        sb6.append(this.field_id);
        sb6.append(" username ");
        sb6.append(this.feedObject.getUsername());
        sb6.append(" mediaType ");
        sb6.append(this.mediaType);
        sb6.append(" localFlag ");
        sb6.append(this.field_localFlag);
        sb6.append(" description ");
        String description = getDescription();
        if (description != null) {
            strSubstring = description.substring(0, Math.min(description.length(), 3));
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        sb6.append(strSubstring);
        sb6.append(" mediaList ");
        sb6.append(ah0.b0.g(getMediaList()));
        return sb6.toString();
    }

    public final boolean isChosenComment() {
        return (this.feedObject.getFunc_flag() & 2) > 0;
    }

    public final boolean isCommentClose() {
        return this.feedObject.getCommentClose() == 1;
    }

    public final boolean isDisableFeedCarousel() {
        zc2 zc2Var;
        zd2 object_extend = this.feedObject.getObject_extend();
        return (object_extend == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null || !zc2Var.getBoolean(11)) ? false : true;
    }

    public final boolean isDisableShowSetRingtoneBtn() {
        return (this.feedObject.getFunc_flag() & 16) > 0;
    }

    public final boolean isEnableShowSetRingtoneBtn() {
        return (this.feedObject.getFunc_flag() & 8) > 0;
    }

    public final boolean isEventClosed() {
        return (this.field_localFlag & 16) != 0;
    }

    public final boolean isEventExpired() {
        return (this.field_localFlag & 32) != 0;
    }

    public final boolean isImageFeed() {
        return this.mediaType == 2;
    }

    public final boolean isLive() {
        return this.mediaType == 9;
    }

    public final boolean isLiveFeed() {
        return this.mediaType == 9;
    }

    public final boolean isLiveFeedExptOn() {
        return Companion.f(this.feedObject);
    }

    public final boolean isLiveNoticeHide() {
        return (this.feedObject.getFunc_flag() & 2048) > 0;
    }

    public final boolean isLongVideo() {
        zd2 object_extend = this.feedObject.getObject_extend();
        return ((object_extend != null ? object_extend.getInteger(2) : 0) & 1) > 0;
    }

    public final boolean isMemberFeed() {
        zd2 object_extend = this.feedObject.getObject_extend();
        return ((object_extend != null ? object_extend.getInteger(2) : 0) & 4) > 0;
    }

    public final boolean isMsgLikeEvent() {
        return this.feedObject.getIncFriendLikeCount() > 0 && this.feedObject.getMsgEventFlag() == 1;
    }

    public final boolean isMvFeed() {
        return this.feedObject.getObjectType() == 2;
    }

    public final boolean isNativeDramaConsumerMode(int consumerMode) {
        tb2 nativeDramaInfo = getNativeDramaInfo();
        return nativeDramaInfo != null && nativeDramaInfo.getInteger(8) == consumerMode;
    }

    public final boolean isNativeDramaFeed() {
        zd2 object_extend = this.feedObject.getObject_extend();
        return (object_extend != null ? (xe2) object_extend.getCustom(51) : null) != null;
    }

    public final boolean isNativeDramaFeedLock() {
        zd2 object_extend = this.feedObject.getObject_extend();
        xe2 xe2Var = object_extend != null ? (xe2) object_extend.getCustom(51) : null;
        return xe2Var != null && xe2Var.getInteger(3) == 0 && xe2Var.getInteger(1) == 0;
    }

    public final boolean isNativeDramaFeedNotFree() {
        zd2 object_extend = this.feedObject.getObject_extend();
        xe2 xe2Var = object_extend != null ? (xe2) object_extend.getCustom(51) : null;
        return xe2Var != null && xe2Var.getInteger(3) == 0;
    }

    public final boolean isNativeDramaPromotionFeed() {
        bj2 bj2Var;
        cj2 cj2Var;
        zd2 object_extend = this.feedObject.getObject_extend();
        return ((object_extend == null || (bj2Var = (bj2) object_extend.getCustom(53)) == null || (cj2Var = (cj2) bj2Var.getCustom(0)) == null) ? 0 : cj2Var.getInteger(0)) != 0;
    }

    public final boolean isNeedCrop(int i16) {
        q04 cropInfo = getCropInfo(i16);
        return cropInfo != null && cropInfo.getBoolean(13);
    }

    public final boolean isNeedVideoCompositionPlay(int i16) {
        return !j42.e0.b(getCropInfo(i16));
    }

    public final boolean isNewLife() {
        fc2 finder_newlife_desc;
        fc2 finder_newlife_desc2;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if ((objectDesc == null || (finder_newlife_desc2 = objectDesc.getFinder_newlife_desc()) == null || finder_newlife_desc2.getInteger(3) != 1) ? false : true) {
            return true;
        }
        FinderObjectDesc objectDesc2 = this.feedObject.getObjectDesc();
        return objectDesc2 != null && (finder_newlife_desc = objectDesc2.getFinder_newlife_desc()) != null && finder_newlife_desc.getInteger(11) == 1;
    }

    public final boolean isNewLifeConnect() {
        fc2 finder_newlife_desc;
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        return (objectDesc == null || (finder_newlife_desc = objectDesc.getFinder_newlife_desc()) == null || finder_newlife_desc.getInteger(11) != 1) ? false : true;
    }

    public final boolean isNewLifeConnectFeed() {
        fc2 finder_newlife_desc;
        FinderObjectDesc objectDesc = getFinderObject().getObjectDesc();
        return (objectDesc == null || (finder_newlife_desc = objectDesc.getFinder_newlife_desc()) == null || finder_newlife_desc.getInteger(11) != 1) ? false : true;
    }

    public final boolean isNotShare() {
        return (checkIsEnableShare(103) || checkIsEnableShare(102)) ? false : true;
    }

    public final boolean isOldVersion() {
        return false;
    }

    public final boolean isOnlySelfSee() {
        return debugOnlySelfSee || (this.feedObject.getObjectStatus() & 1) != 0;
    }

    public final boolean isPostFailed() {
        return (this.field_localFlag & 2) != 0;
    }

    public final boolean isPostFailedCanRetry() {
        return (this.field_localFlag & 4) == 0;
    }

    public final boolean isPostFakeOk() {
        return (this.field_localFlag & 64) != 0;
    }

    public final boolean isPostFinish() {
        return (this.field_localFlag & 3) == 0;
    }

    public final boolean isPostFromMP() {
        return (this.feedObject.getFunc_flag() & 64) > 0;
    }

    public final boolean isPostNoAuth() {
        return (this.field_localFlag & 8) != 0;
    }

    /* renamed from: isPreview, reason: from getter */
    public final boolean getIsPreview() {
        return this.isPreview;
    }

    public final boolean isPrivate() {
        return this.feedObject.getPrivateFlag() == 1;
    }

    public final boolean isProductAttached() {
        zd2 object_extend = this.feedObject.getObject_extend();
        return ((object_extend != null ? object_extend.getInteger(2) : 0) & 2) > 0;
    }

    public final boolean isProfileShowFromSns() {
        return (this.feedObject.getFunc_flag() & 32) > 0;
    }

    public final boolean isQAFeed() {
        return this.feedObject.getObjectType() == 6;
    }

    /* renamed from: isRelatedItem, reason: from getter */
    public final boolean getIsRelatedItem() {
        return this.isRelatedItem;
    }

    public final boolean isReplayLiveFeed() {
        ay1 ay1Var;
        if (!isLiveFeed()) {
            return false;
        }
        int i16 = xb5.g.f422276a;
        jp1 liveInfo = this.feedObject.getLiveInfo();
        int integer = (liveInfo == null || (ay1Var = (ay1) liveInfo.getCustom(28)) == null) ? 0 : ay1Var.getInteger(0);
        return integer == 2 || integer == 8 || integer == 16;
    }

    public final boolean isReplayVideo() {
        zd2 object_extend = this.feedObject.getObject_extend();
        return ((object_extend != null ? object_extend.getInteger(2) : 0) & 8) > 0;
    }

    public final boolean isSelfFeed() {
        return j42.i0.C(this.feedObject);
    }

    public final boolean isSelfLimitedFeed() {
        return j42.i0.D(this.feedObject);
    }

    public final boolean isSelfMasterFeed() {
        String username;
        FinderObject finderObject = this.feedObject;
        oh5.g gVar = j42.i0.f276623a;
        k12.b bVar = k12.b.f285577e;
        if (finderObject == null || (username = finderObject.getUsername()) == null) {
            username = "";
        }
        return bVar.H1(username);
    }

    public final boolean isShowSetRingtoneBtn() {
        return (this.feedObject.getFunc_flag() & 4) > 0;
    }

    public final boolean isSupportCache() {
        return (this.feedObject.getFunc_flag() & 128) > 0;
    }

    public final boolean isUrlValid() {
        ed2 client_local_buffer = this.feedObject.getClient_local_buffer();
        long j16 = client_local_buffer != null ? client_local_buffer.getLong(0) : 0L;
        if (j16 == 0) {
            ed2 client_local_buffer2 = this.feedObject.getClient_local_buffer();
            if (client_local_buffer2 != null) {
                client_local_buffer2.set(0, Long.valueOf(nt0.kc.c()));
            }
        } else if (j16 + (this.feedObject.getUrlValidDuration() * 1000) <= nt0.kc.c()) {
            return false;
        }
        return true;
    }

    public final boolean isVideo() {
        return this.mediaType == 4;
    }

    public final q04 mediaExt(String mediaId) {
        LinkedList list;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        k14 k14Var = this.field_mediaExtList;
        Object obj = null;
        if (k14Var == null || (list = k14Var.getList(0)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((q04) next).getString(9), mediaId)) {
                obj = next;
                break;
            }
        }
        return (q04) obj;
    }

    public final boolean replaceMultiTaskWithSeeLater() {
        return (this.feedObject.getFunc_flag() & 512) > 0;
    }

    public final void setBizInfo(wq4.mj mjVar) {
        this.bizInfo = mjVar;
    }

    public final void setCardDescLayout(rb5.a aVar) {
        this.cardDescLayout = aVar;
    }

    public final void setClipListExt(LinkedList<FinderItem> value) {
        LinkedList list;
        LinkedList list2;
        kotlin.jvm.internal.o.g(value, "value");
        this._clipListExt.clear();
        this._clipListExt.addAll(value);
        if (this.field_clipList == null) {
            this.field_clipList = new g04();
        }
        g04 g04Var = this.field_clipList;
        if (g04Var != null && (list2 = g04Var.getList(0)) != null) {
            list2.clear();
        }
        for (FinderItem finderItem : value) {
            g04 g04Var2 = this.field_clipList;
            if (g04Var2 != null && (list = g04Var2.getList(0)) != null) {
                list.add(Companion.h(finderItem));
            }
        }
    }

    public final void setColumnId(int i16) {
        this.columnId = i16;
    }

    public final void setCommentCount(int i16) {
        this.feedObject.hashCode();
        getCommentCount();
        getCommentCount();
        this.feedObject.setCommentCount(i16);
    }

    public final void setCommentList(LinkedList<FinderCommentInfo> value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.feedObject.setCommentList(value);
    }

    public final void setCommentProductPosted(boolean z16) {
        zd2 object_extend = this.feedObject.getObject_extend();
        if (object_extend != null) {
            long j16 = object_extend.getLong(30);
            long j17 = z16 ? j16 | 16 : j16 & (-17);
            zd2 object_extend2 = this.feedObject.getObject_extend();
            if (object_extend2 == null) {
                return;
            }
            object_extend2.set(30, Long.valueOf(j17));
        }
    }

    public final void setCommentScene(int i16) {
        this.commentScene = i16;
    }

    public final void setComment_close(int i16) {
        this.feedObject.setCommentClose(i16);
    }

    public final void setCreateTime(int i16) {
        this.feedObject.setCreatetime(i16);
    }

    public final void setCustomData(nv0 nv0Var) {
        this.field_customData = nv0Var;
    }

    public final void setDescLayout(rb5.a aVar) {
        this.descLayout = aVar;
    }

    public final void setDescription(String value) {
        String strSubstring;
        kotlin.jvm.internal.o.g(value, "value");
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if (objectDesc != null) {
            int length = value.length();
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    strSubstring = "";
                    break;
                }
                if (!(value.charAt(i16) == '\n')) {
                    strSubstring = value.substring(i16);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    break;
                }
                i16++;
            }
            objectDesc.setDescription(strSubstring);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((w90.e) xVar).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, value);
        this.descriptionSpan = spannableStringI;
        setDescriptionFullSpan(spannableStringI);
        com.tencent.mm.sdk.platformtools.m2.s(TAG, "unexpecting write!", null);
    }

    public final void setDescriptionFullSpan(SpannableString spannableString) {
        this.descriptionFullSpan = spannableString;
    }

    public final void setDescriptionSpan(SpannableString spannableString) {
        this.descriptionSpan = spannableString;
    }

    public final void setDisableHelpPromotion(boolean z16) {
        zd2 object_extend = this.feedObject.getObject_extend();
        if (object_extend != null) {
            long j16 = object_extend.getLong(30);
            long j17 = z16 ? j16 | 32 : j16 & (-33);
            zd2 object_extend2 = this.feedObject.getObject_extend();
            if (object_extend2 == null) {
                return;
            }
            object_extend2.set(30, Long.valueOf(j17));
        }
    }

    public final void setEcSource(String str) {
        this.ecSource = str;
    }

    public final void setEncryptedObjectId(String str) {
        this.encryptedObjectId = str;
    }

    public final void setEnhanceTriggerConfig(pw0 pw0Var) {
        this.enhanceTriggerConfig = pw0Var;
    }

    public final void setEventClosed() {
        this.field_localFlag |= 16;
    }

    public final void setEventExpired() {
        this.field_localFlag |= 32;
    }

    public final void setExtReading(ex0 value) {
        kotlin.jvm.internal.o.g(value, "value");
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if (objectDesc == null) {
            return;
        }
        objectDesc.setExtReading(value);
    }

    public final void setFavCount(int i16) {
        this.feedObject.setFavCount(i16);
    }

    public final void setFavFlag(int i16) {
        this.feedObject.setFavFlag(i16);
    }

    public final void setFeedObject(FinderObject value) {
        yx0 flow_card_desc;
        String string;
        yx0 flow_card_desc2;
        kotlin.jvm.internal.o.g(value, "value");
        this.mediaType = j42.i0.i(value);
        this.field_createTime = value.getCreatetime();
        this.field_id = value.getId();
        String username = value.getUsername();
        String str = "";
        if (username == null) {
            username = "";
        }
        this.field_username = username;
        fixMediaType(value);
        this.feedObject = value;
        this.field_finderObject = value;
        updateNicknameAndDesc(value);
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        String string2 = (objectDesc == null || (flow_card_desc2 = objectDesc.getFlow_card_desc()) == null) ? null : flow_card_desc2.getString(0);
        if (!(string2 == null || string2.length() == 0)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            FinderObjectDesc objectDesc2 = this.feedObject.getObjectDesc();
            if (objectDesc2 != null && (flow_card_desc = objectDesc2.getFlow_card_desc()) != null && (string = flow_card_desc.getString(0)) != null) {
                str = string;
            }
            ((w90.e) xVar).getClass();
            this.flowCardDescSpan = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
        }
        float fQ = is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a) * 15.0f;
        if (preMeasuredTextView == null && Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            MMNeat7extView mMNeat7extView = new MMNeat7extView(com.tencent.mm.sdk.platformtools.a3.f181960a);
            mMNeat7extView.setMaxLines(2);
            mMNeat7extView.l(1, 15.0f);
            mMNeat7extView.j(TextUtils.TruncateAt.END, mMNeat7extView.getPaint().measureText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ctd)) * 1.1f);
            preMeasuredTextView = mMNeat7extView;
        }
        MMNeat7extView mMNeat7extView2 = preMeasuredTextView;
        if (mMNeat7extView2 != null) {
            mMNeat7extView2.l(1, fQ);
        }
        String str2 = TAG;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "preMeasuredTextView setText descriptionFullSpan=" + ((Object) this.descriptionFullSpan), null);
        MMNeat7extView mMNeat7extView3 = preMeasuredTextView;
        if (mMNeat7extView3 != null) {
            mMNeat7extView3.b(this.descriptionFullSpan);
        }
        MMNeat7extView mMNeat7extView4 = preMeasuredTextView;
        this.descLayout = mMNeat7extView4 != null ? mMNeat7extView4.i(layoutWidth, Integer.MAX_VALUE) : null;
        SpannableString spannableString = this.flowCardDescSpan;
        if (!(spannableString == null || spannableString.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "preMeasuredTextView setText flowCardDescSpan=" + ((Object) this.flowCardDescSpan), null);
            MMNeat7extView mMNeat7extView5 = preMeasuredTextView;
            if (mMNeat7extView5 != null) {
                mMNeat7extView5.b(this.flowCardDescSpan);
            }
            MMNeat7extView mMNeat7extView6 = preMeasuredTextView;
            this.cardDescLayout = mMNeat7extView6 != null ? mMNeat7extView6.i(layoutWidth, Integer.MAX_VALUE) : null;
        }
        com.tencent.mm.protobuf.e eVarFromJson = new pw0().fromJson(this.feedObject.getPosTriggerConfig());
        kotlin.jvm.internal.o.e(eVarFromJson, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderEnhanceTypeList");
        this.enhanceTriggerConfig = (pw0) eVarFromJson;
        if (this.fromType != 16) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String strValueOf = String.valueOf(this.descriptionFullSpan);
            ((w90.e) xVar2).getClass();
            this.descriptionSpan = com.tencent.mm.pluginsdk.ui.span.a0.n(context2, strValueOf, 0.0f);
        }
    }

    public final void setFeedSource(int i16) {
        this.feedSource = i16;
    }

    public final void setFinderCommentClose() {
        FinderObject finderObject = this.feedObject;
        int commentClose = finderObject.getCommentClose();
        Pattern pattern = ah0.v.f3296a;
        finderObject.setCommentClose(commentClose | 1);
    }

    public final void setFlowCardDescSpan(SpannableString spannableString) {
        this.flowCardDescSpan = spannableString;
    }

    public final void setFoldedLayout(ay0 ay0Var) {
        this.foldedLayout = ay0Var;
    }

    public final void setFollowCount(int i16) {
        this.feedObject.setFollowCount(i16);
    }

    public final void setForwardCount(int i16) {
        this.feedObject.setForwardCount(i16);
    }

    public final void setFriendLikeCount(int i16) {
        this.feedObject.setFriendLikeCount(i16);
    }

    public final void setFromType(int i16) {
        this.fromType = i16;
    }

    public final void setLastPlayTime(long j16) {
        kg2 playhistory_info = this.feedObject.getPlayhistory_info();
        if (playhistory_info == null) {
            return;
        }
        playhistory_info.set(1, Long.valueOf(j16));
    }

    public final void setLikeCount(int i16) {
        this.feedObject.setLikeCount(i16);
    }

    public final void setLikeFlag(int i16) {
        this.feedObject.setLikeFlag(i16);
    }

    public final void setLikeList(LinkedList<FinderCommentInfo> value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.feedObject.setLikeList(value);
    }

    public final void setLiveFinderMedia(q04 q04Var) {
        this.liveFinderMedia = q04Var;
    }

    public final void setLiveInfo(jp1 jp1Var) {
        this.feedObject.setLiveInfo(jp1Var);
    }

    public final void setLiveNoticeHide() {
        FinderObject finderObject = this.feedObject;
        finderObject.setFunc_flag(finderObject.getFunc_flag() | 2048);
    }

    public final void setLiveNoticeShow() {
        FinderObject finderObject = this.feedObject;
        int func_flag = finderObject.getFunc_flag();
        Pattern pattern = ah0.v.f3296a;
        finderObject.setFunc_flag(func_flag & (-2049));
    }

    public final void setLocalId(long j16) {
        this.field_localId = j16;
    }

    public final void setLocation(a72 value) {
        kotlin.jvm.internal.o.g(value, "value");
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if (objectDesc == null) {
            return;
        }
        objectDesc.setLocation(value);
    }

    public final void setMediaExtList(LinkedList<q04> value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (this.field_mediaExtList == null) {
            this.field_mediaExtList = new k14();
        }
        this.field_mediaExtList.set(0, value);
    }

    public final void setMediaList(LinkedList<q04> value) {
        kotlin.jvm.internal.o.g(value, "value");
        String str = TAG;
        StringBuilder sb6 = new StringBuilder("setMediaList ");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.s(str, sb6.toString(), null);
        FinderObjectDesc objectDesc = this.feedObject.getObjectDesc();
        if (objectDesc != null) {
            LinkedList<FinderMedia> linkedList = new LinkedList<>();
            for (q04 q04Var : value) {
                kotlin.jvm.internal.o.g(q04Var, "<this>");
                FinderMedia finderMedia = new FinderMedia();
                finderMedia.setUrl(q04Var.getString(0));
                finderMedia.setThumbUrl(q04Var.getString(1));
                finderMedia.setMediaType(q04Var.getInteger(2));
                finderMedia.setVideoDuration(q04Var.getInteger(3));
                finderMedia.setWidth(q04Var.getFloat(4));
                finderMedia.setHeight(q04Var.getFloat(5));
                finderMedia.setMd5sum(q04Var.getString(6));
                finderMedia.setFileSize(q04Var.getInteger(7));
                finderMedia.setBitrate(q04Var.getInteger(8));
                LinkedList<v72> spec = finderMedia.getSpec();
                spec.clear();
                spec.addAll(q04Var.getList(15));
                finderMedia.setCoverUrl(q04Var.getString(16));
                finderMedia.setDecodeKey(q04Var.getString(17));
                finderMedia.setUrl_token(q04Var.getString(18));
                finderMedia.setThumb_url_token(q04Var.getString(19));
                finderMedia.setCover_url_token(q04Var.getString(20));
                finderMedia.setCodec_info((u72) q04Var.getCustom(22));
                z51 z51Var = new z51();
                z51Var.getList(0).addAll(q04Var.getList(43));
                z51Var.set(1, q04Var.getString(54));
                z51Var.set(2, q04Var.getString(55));
                finderMedia.setHls_spec(z51Var);
                finderMedia.setHot_flag(q04Var.getInteger(39));
                finderMedia.setHalf_rect((q51) q04Var.getCustom(34));
                oh5.g gVar = c70.f119444a;
                if (((Number) ((o32.g) ((oh5.n) c70.f119467x).getValue()).p()).intValue() == 0) {
                    finderMedia.setFull_thumb_url(q04Var.getString(25));
                    finderMedia.setFull_thumb_url_token(q04Var.getString(26));
                    finderMedia.setFull_url(q04Var.getString(28));
                    finderMedia.setFull_width(q04Var.getFloat(29));
                    finderMedia.setFull_height(q04Var.getFloat(30));
                    finderMedia.setFull_md5sum(q04Var.getString(31));
                    finderMedia.setFull_file_size(q04Var.getInteger(32));
                    finderMedia.setFull_bitrate(q04Var.getInteger(33));
                }
                finderMedia.setCard_show_style(q04Var.getInteger(51));
                finderMedia.setVideo_title(q04Var.getString(58));
                r51 r51Var = new r51();
                r51Var.getList(0).addAll(r51Var.getList(0));
                finderMedia.setHdr_spec(r51Var);
                t72 t72Var = (t72) q04Var.getCustom(56);
                if (t72Var != null) {
                    com.tencent.mm.protobuf.f from = new t72().parseFrom(t72Var.toByteArray());
                    kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMediaCdnInfo");
                    finderMedia.setMedia_cdn_info((t72) from);
                }
                finderMedia.setMedia_cdn_info_bytes(q04Var.getByteString(66));
                finderMedia.setLivephoto((hw1) q04Var.getCustom(67));
                linkedList.add(finderMedia);
            }
            objectDesc.setMedia(linkedList);
        }
        if (this.feedObject.getId() == 0) {
            setMediaExtList(value);
        }
    }

    public final void setMediaType(int i16) {
        this.mediaType = i16;
    }

    public final void setMentionListSelected(int i16) {
        this.feedObject.setMentionedListSelected(i16);
    }

    public final void setMsgId(long j16) {
        this.msgId = j16;
    }

    public final void setMsgTalker(String str) {
        this.msgTalker = str;
    }

    public final void setNickName(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.feedObject.setNickname(value);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((w90.e) xVar).getClass();
        this.nickNameSpan = com.tencent.mm.pluginsdk.ui.span.a0.i(context, value);
    }

    public final void setNickNameSpan(SpannableString spannableString) {
        this.nickNameSpan = spannableString;
    }

    public final void setObjectNonceId(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.feedObject.setObjectNonceId(value);
    }

    public final void setPostFailed() {
        this.field_localFlag = (this.field_localFlag | 2) & (-2);
    }

    public final void setPostFailedAndNoAuth() {
        setPostFailed();
        this.field_localFlag |= 8;
    }

    public final void setPostFailedAndNotRetry(int i16) {
        setPostFailed();
        this.field_localFlag |= 4;
        if (i16 == -4065) {
            setEventExpired();
        } else {
            if (i16 != -4059) {
                return;
            }
            setEventClosed();
        }
    }

    public final void setPostFakeOk() {
        this.field_localFlag = (this.field_localFlag & (-2) & (-3)) | 64;
    }

    public final void setPostFinish() {
        this.field_localFlag = this.field_localFlag & (-2) & (-3) & (-65);
    }

    public final void setPostInfo(v04 field_postinfo) {
        kotlin.jvm.internal.o.g(field_postinfo, "field_postinfo");
        this.field_postinfo = field_postinfo;
    }

    public final void setPostWaiting() {
        this.field_localFlag = 1;
    }

    public final void setPreview(boolean z16) {
        this.isPreview = z16;
    }

    public final void setPrivate_flag(int i16) {
        this.feedObject.setPrivateFlag(i16);
    }

    public final void setProfileTabIndex(int i16) {
        this.profileTabIndex = i16;
    }

    public final void setProfileTabScene(int i16) {
        this.profileTabScene = i16;
    }

    public final void setProfileTabSize(int i16) {
        this.profileTabSize = i16;
    }

    public final void setReadCount(int i16) {
        this.feedObject.setReadCount(i16);
    }

    public final void setRefObjectContact(FinderContact value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.feedObject.setRefObjectContact(value);
    }

    public final void setRefObjectFlag(long j16) {
        this.feedObject.setRefObjectFlag(j16);
    }

    public final void setRefObjectId(long j16) {
        this.feedObject.setRefObjectId(j16);
    }

    public final void setRelatedFeedId(long j16) {
        this.relatedFeedId = j16;
    }

    public final void setRelatedItem(boolean z16) {
        this.isRelatedItem = z16;
    }

    public final void setShareScene(int i16) {
        this.shareScene = i16;
    }

    public final void setShowExtendLink(boolean z16) {
        this.showExtendLink = z16;
    }

    public final void setStickyTime(int i16) {
        this.feedObject.setStickyTime(i16);
    }

    public final void setTopicClickExtra(com.tencent.mm.plugin.finder.assist.r0 r0Var) {
        kotlin.jvm.internal.o.g(r0Var, "<set-?>");
        this.topicClickExtra = r0Var;
    }

    /* renamed from: setUnreadExpiredTime-VKZWuLQ */
    public final void m129setUnreadExpiredTimeVKZWuLQ(long j16) {
        this.unreadExpiredTime = j16;
    }

    public final void setUserName(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.feedObject.setUsername(value);
    }

    public final boolean showEmotionBubble() {
        return (this.feedObject.getFunc_flag() & 16384) > 0;
    }

    public final boolean showRedPacketBubble() {
        return (this.feedObject.getFunc_flag() & 4096) > 0;
    }

    public final boolean showSeeLaterInVideo() {
        return (this.feedObject.getFunc_flag() & 1024) > 0;
    }

    public final void trackDraftPost(String stage) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(stage, "stage");
        try {
            v04 v04Var = this.field_postinfo;
            if (v04Var != null) {
                String str = "localId:" + getLocalId() + ", localFlag:" + this.field_localFlag + ", uploadState:" + v04Var.getInteger(2) + ", tryCount:" + v04Var.getInteger(1) + ", utilNow:" + (nt0.kc.a() - v04Var.getLong(6)) + "ms, mediaProcessCost:" + v04Var.getLong(8) + "ms, uploadCost:" + v04Var.getLong(9) + "ms, doSceneCost:" + v04Var.getLong(10) + "ms, totalCost:" + v04Var.getLong(7) + "ms";
                String str2 = "localId:" + getLocalId() + ", mediaList: ";
                int i16 = 0;
                for (Object obj : getMediaExtList()) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    str2 = str2 + "Index" + i16 + ", fileSize:" + ((com.tencent.mm.vfs.w6.l(r9.getString(0)) / 1024.0f) / 1024.0f) + "MB, mediaType:" + ((q04) obj).getInteger(2) + "; ";
                    i16 = i17;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DraftPostLog", "stage:" + stage + ' ' + str, null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DraftPostLog", "stage:" + stage + ' ' + str2, null);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DraftPostLog", "stage:" + stage + " localId:" + getLocalId() + ", postInfo is null", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DraftPostLog", "exception: " + th6, null);
        }
    }

    public final void trackPost(String stage) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(stage, "stage");
        try {
            v04 v04Var = this.field_postinfo;
            if (v04Var != null) {
                String str = "localId:" + getLocalId() + ", localFlag:" + this.field_localFlag + ", uploadState:" + v04Var.getInteger(2) + ", tryCount:" + v04Var.getInteger(1) + ", utilNow:" + (nt0.kc.a() - v04Var.getLong(6)) + "ms, mediaProcessCost:" + v04Var.getLong(8) + "ms, uploadCost:" + v04Var.getLong(9) + "ms, doSceneCost:" + v04Var.getLong(10) + "ms, totalCost:" + v04Var.getLong(7) + "ms";
                String str2 = "localId:" + getLocalId() + ", mediaList: ";
                int i16 = 0;
                for (Object obj : getMediaExtList()) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    str2 = str2 + "Index" + i16 + ", fileSize:" + ((com.tencent.mm.vfs.w6.l(r9.getString(0)) / 1024.0f) / 1024.0f) + "MB, mediaType:" + ((q04) obj).getInteger(2) + "; ";
                    i16 = i17;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PostLog", "stage:" + stage + ' ' + str, null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PostLog", "stage:" + stage + ' ' + str2, null);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PostLog", "stage:" + stage + " localId:" + getLocalId() + ", postInfo is null", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostLog", "exception: " + th6, null);
        }
    }

    public final void updateFinderObject(FinderObject svrFeed) {
        kotlin.jvm.internal.o.g(svrFeed, "svrFeed");
        this.field_username = svrFeed.getUsername();
        this.field_finderObject = svrFeed;
        setFeedObject(svrFeed);
        this.field_id = svrFeed.getId();
        this.field_createTime = svrFeed.getCreatetime();
    }

    public final void updateNicknameAndDesc() {
        updateNicknameAndDesc(this.feedObject);
    }

    /* renamed from: getCreateTime */
    public final long m130getCreateTime() {
        return this.field_createTime;
    }

    public final void updateNicknameAndDesc(FinderObject obj) {
        String nickname;
        String description;
        String description2;
        String string;
        kotlin.jvm.internal.o.g(obj, "obj");
        wq4.mj bizInfoByObject = getBizInfoByObject(obj);
        if (bizInfoByObject == null || (nickname = bizInfoByObject.getString(1)) == null) {
            nickname = obj.getNickname();
        }
        if (j42.i0.B(this.feedObject)) {
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            FinderObject finderObject = this.feedObject;
            ((dz0.w6) f5Var).getClass();
            wq4.f1 f1VarB = j42.b0.b(finderObject);
            if (f1VarB != null && (string = f1VarB.getString(0)) != null) {
                nickname = string;
            }
        }
        String str = "";
        if (this.fromType == 16) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (nickname == null) {
                nickname = "";
            }
            Spanned spannedC = com.tencent.mm.plugin.finder.search.k4.f118307a.c(nickname, "");
            ((w90.e) xVar).getClass();
            this.nickNameSpan = com.tencent.mm.pluginsdk.ui.span.a0.n(context, spannedC, 0.0f);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
            FinderObjectDesc objectDesc = obj.getObjectDesc();
            if (objectDesc != null && (description2 = objectDesc.getDescription()) != null) {
                str = description2;
            }
            String strLc = ((dz0.d2) paVar).lc(str);
            ((w90.e) xVar2).getClass();
            this.descriptionSpan = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strLc, 0.0f);
        } else {
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            if (nickname == null) {
                nickname = "";
            }
            ((w90.e) xVar3).getClass();
            this.nickNameSpan = com.tencent.mm.pluginsdk.ui.span.a0.i(context3, nickname);
            x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
            Context context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            FinderObjectDesc objectDesc2 = obj.getObjectDesc();
            if (objectDesc2 != null && (description = objectDesc2.getDescription()) != null) {
                str = description;
            }
            ((w90.e) xVar4).getClass();
            this.descriptionSpan = com.tencent.mm.pluginsdk.ui.span.a0.i(context4, str);
        }
        setDescriptionFullSpan(createDescriptionFullSpan());
    }
}
